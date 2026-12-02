package com.integritylabs.attendsecure.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QrGenerateRequest {

    private Long facultyId;

    private Long subjectId;

}