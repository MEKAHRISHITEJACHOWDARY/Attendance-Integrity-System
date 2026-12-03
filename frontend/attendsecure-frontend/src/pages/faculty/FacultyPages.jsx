import { DataTable, Page, useApi } from "../../components/Page";
import { AttendanceBar, TrustChip } from "../../components/Dashboard";
import { byStudent } from "../../utils/attendance";

const subjectColumns = [["Code", "subjectCode"], ["Subject", "subjectName"], ["Assigned on", "assignedDate"]];

export function FacultySubjects() {
    const subjects = useApi("/api/v1/me/subjects");
    return (
        <Page role="FACULTY" title="My Subjects" error={subjects.error}>
            <DataTable columns={subjectColumns} rows={subjects.data} empty="No subjects assigned. Ask the admin." />
        </Page>
    );
}

export function FacultyStudents() {
    const students = useApi("/api/v1/students");
    const me = useApi("/api/v1/me");
    const records = useApi(me.data ? `/api/v1/attendance/faculty/${me.data.id}` : null);
    const totals = byStudent(records.data);
    return (
        <Page role="FACULTY" title="Students" error={students.error || me.error || records.error}>
            <DataTable rows={students.data} columns={[
                ["Roll number", "rollNumber"], ["Name", "fullName"], ["Department", "department"],
                ["Year", "year"], ["Section", "section"],
                ["Attendance in your classes", (s) => records.data ? <AttendanceBar {...totals[s.studentId]} /> : "-"],
                ["Trust score", (s) => <TrustChip score={s.trustScore} />],
            ]} />
        </Page>
    );
}
