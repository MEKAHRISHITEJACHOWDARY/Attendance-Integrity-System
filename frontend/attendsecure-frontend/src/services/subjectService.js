import api from "./axiosConfig";


const subjectService = {


    getAllSubjects: () => {
        return api.get("/api/v1/subjects");
    },


    getSubjectById:(id)=>{
        return api.get(`/api/v1/subjects/${id}`);
    },


    createSubject:(subject)=>{
        return api.post("/api/v1/subjects",subject);
    },


    updateSubject:(id,subject)=>{
        return api.put(`/api/v1/subjects/${id}`,subject);
    },


    deleteSubject:(id)=>{
        return api.delete(`/api/v1/subjects/${id}`);
    }

};


export default subjectService;