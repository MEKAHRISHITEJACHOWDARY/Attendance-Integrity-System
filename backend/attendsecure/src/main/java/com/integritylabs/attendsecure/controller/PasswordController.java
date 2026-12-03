package com.integritylabs.attendsecure.controller;

import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.AdminRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Lets any signed-in user change their own password. The account comes from the token. */
@RestController
@RequestMapping("/api/v1/me/password")
public class PasswordController {

    public record PasswordChange(String currentPassword, String newPassword) {
    }

    private final AdminRepository admins;
    private final FacultyRepository faculty;
    private final StudentRepository students;
    private final PasswordEncoder encoder;

    public PasswordController(AdminRepository admins, FacultyRepository faculty,
            StudentRepository students, PasswordEncoder encoder) {
        this.admins = admins;
        this.faculty = faculty;
        this.students = students;
        this.encoder = encoder;
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void change(@RequestBody PasswordChange request, Authentication auth) {
        String email = auth.getName();
        switch (auth.getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_ADMIN" -> {
                var user = admins.findByEmail(email).orElseThrow(this::missing);
                update(request, user.getPassword(), hash -> {
                    user.setPassword(hash);
                    admins.save(user);
                });
            }
            case "ROLE_FACULTY" -> {
                var user = faculty.findByEmail(email).orElseThrow(this::missing);
                update(request, user.getPassword(), hash -> {
                    user.setPassword(hash);
                    faculty.save(user);
                });
            }
            default -> {
                var user = students.findByEmail(email).orElseThrow(this::missing);
                update(request, user.getPassword(), hash -> {
                    user.setPassword(hash);
                    students.save(user);
                });
            }
        }
    }

    // 400, not 401: a wrong current password must not sign the user out.
    private void update(PasswordChange request, String storedHash, Consumer<String> save) {
        String current = request.currentPassword();
        String next = request.newPassword();
        if (current == null || !encoder.matches(current, storedHash)) {
            throw bad("Current password is incorrect");
        }
        // BCrypt only uses the first 72 bytes.
        if (next == null || next.length() < 8 || next.isBlank()
                || next.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw bad("New password must be 8 to 72 characters");
        }
        if (next.equals(current)) {
            throw bad("New password must be different from the current one");
        }
        save.accept(encoder.encode(next));
    }

    private ResponseStatusException bad(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    private ResourceNotFoundException missing() {
        return new ResourceNotFoundException("Account not found");
    }
}
