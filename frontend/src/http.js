import axios from 'axios';

export const http = axios.create({
   baseURL: "/api",
   headers: {"content-type": "application/json"}
});

http.interceptors.response.use(
    (res) => res,
    (error) =>{
        console.error('API Error', error.response?.data || error.message);
        return Promise.reject(error);
    }
);