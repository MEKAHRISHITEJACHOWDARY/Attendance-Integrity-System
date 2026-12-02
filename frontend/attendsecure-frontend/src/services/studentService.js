import api from "./axiosConfig";


const studentService = {

    getAllStudents: () => {
        return api.get("/api/v1/students");
    },


    getStudentById: (id) => {
        return api.get(`/api/v1/students/${id}`);
    },


    createStudent: (student) => {
        return api.post("/api/v1/students", student);
    },


    updateStudent: (id, student) => {
        return api.put(`/api/v1/students/${id}`, student);
    },


    deleteStudent: (id) => {
        return api.delete(`/api/v1/students/${id}`);
    }

};


export default studentService;