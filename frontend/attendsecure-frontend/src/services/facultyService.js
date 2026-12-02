import api from "./axiosConfig";

const facultyService = {

    getAllFaculty: () => {
        return api.get("/api/v1/faculty");
    },

    getFacultyById: (id) => {
        return api.get(`/api/v1/faculty/${id}`);
    },

    createFaculty: (faculty) => {

        console.log("===============================");
        console.log("facultyService.createFaculty()");
        console.log(faculty);

        return api.post("/api/v1/faculty", faculty);

    },

    updateFaculty: (id, faculty) => {
        return api.put(`/api/v1/faculty/${id}`, faculty);
    },

    deleteFaculty: (id) => {
        return api.delete(`/api/v1/faculty/${id}`);
    }

};

export default facultyService;