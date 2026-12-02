    import api from "./axiosConfig";


const attendanceService = {


    getStudentAttendance:(studentId)=>{
        return api.get(
          `/api/v1/attendance/student/${studentId}`
        );
    },


    getFacultyAttendance:(facultyId)=>{
        return api.get(
          `/api/v1/attendance/faculty/${facultyId}`
        );
    },


    getSubjectAttendance:(subjectId)=>{
        return api.get(
          `/api/v1/attendance/subject/${subjectId}`
        );
    }


};


export default attendanceService;