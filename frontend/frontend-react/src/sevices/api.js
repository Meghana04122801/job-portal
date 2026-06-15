import axios from "axios";

const API = axios.create({
    baseURL: "http://localhost:8000"
});

const SPRING_API = axios.create({
    baseURL: "http://localhost:8080"
});

const springPathMap = {
    "/register": "/api/users/register",
    "/login": "/api/users/login",
    "/jobs": "/api/jobs",
    "/applications": "/api/applications"
};

function toSpringPath(url = "") {
    if (url.startsWith("/jobs/")) {
        return `/api${url}`;
    }

    if (url.startsWith("/applications/")) {
        return `/api${url}`;
    }

    return springPathMap[url] || url;
}

API.interceptors.response.use(
    (response) => response,
    async (error) => {
        const gatewayUnavailable = !error.response;
        const originalRequest = error.config;

        if (!gatewayUnavailable || originalRequest._springFallback) {
            return Promise.reject(error);
        }

        originalRequest._springFallback = true;

        return SPRING_API.request({
            ...originalRequest,
            baseURL: "http://localhost:8080",
            url: toSpringPath(originalRequest.url)
        });
    }
);

export default API;
