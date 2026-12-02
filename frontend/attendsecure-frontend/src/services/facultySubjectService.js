import api from "./axiosConfig";


const facultySubjectService = {


    getAllAssignments: () => {

        return api.get("/api/v1/faculty-subjects");

    },


    assignSubject: (data) => {

        return api.post(
            "/api/v1/faculty-subjects",
            data
        );

    },


    deleteAssignment: (id) => {

        return api.delete(
            `/api/v1/faculty-subjects/${id}`
        );

    }


};


export default facultySubjectService;