import api from "./axiosConfig";


const qrService = {


    generateQR:(data)=>{
        return api.post(
            "/api/v1/qr/generate",
            data
        );
    },


    validateQR:(data)=>{
        return api.post(
            "/api/v1/qr/validate",
            data
        );
    }


};


export default qrService;