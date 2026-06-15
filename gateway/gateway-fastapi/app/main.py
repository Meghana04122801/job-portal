from fastapi import FastAPI, HTTPException, Query
from fastapi.middleware.cors import CORSMiddleware
import requests

app = FastAPI(title="Job Portal Gateway")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

SPRING_URL = "http://localhost:8080"


def send_request(method: str, path: str, **kwargs):
    try:
        response = requests.request(method, f"{SPRING_URL}{path}", timeout=10, **kwargs)
    except requests.RequestException as exc:
        raise HTTPException(status_code=503, detail=f"Spring Boot backend unavailable: {exc}")

    if response.status_code >= 400:
        raise HTTPException(status_code=response.status_code, detail=response.text)

    content_type = response.headers.get("content-type", "")
    if "application/json" in content_type:
        return response.json()

    return response.text


@app.get("/health")
def health():
    return {"status": "UP", "gateway": "FastAPI", "backend": SPRING_URL}


# USER AUTH
@app.post("/register")
def register(user: dict):
    return send_request("POST", "/api/users/register", json=user)


@app.post("/login")
def login(user: dict):
    return send_request("POST", "/api/users/login", json=user)


# JOB POSTING AND LISTING
@app.get("/jobs")
def get_jobs(
    search: str | None = Query(default=None),
    skills: str | None = Query(default=None),
    interests: str | None = Query(default=None),
    location: str | None = Query(default=None),
):
    params = {
        "search": search,
        "skills": skills,
        "interests": interests,
        "location": location,
    }
    clean_params = {key: value for key, value in params.items() if value}

    return send_request("GET", "/api/jobs", params=clean_params)


@app.get("/jobs/{job_id}")
def get_job_details(job_id: int):
    return send_request("GET", f"/api/jobs/{job_id}")


@app.post("/jobs")
def create_job(job: dict):
    return send_request("POST", "/api/jobs", json=job)


@app.put("/jobs/{job_id}")
def update_job(job_id: int, job: dict):
    return send_request("PUT", f"/api/jobs/{job_id}", json=job)


@app.delete("/jobs/{job_id}")
def delete_job(job_id: int):
    return send_request("DELETE", f"/api/jobs/{job_id}")


# APPLICATION SUBMISSION AND TRACKING
@app.post("/applications")
def submit_application(application: dict):
    return send_request("POST", "/api/applications", json=application)


@app.get("/applications")
def get_applications():
    return send_request("GET", "/api/applications")


@app.get("/applications/track")
def track_applications(email: str):
    return send_request("GET", "/api/applications/track", params={"email": email})


@app.get("/applications/{application_id}")
def get_application(application_id: int):
    return send_request("GET", f"/api/applications/{application_id}")


@app.put("/applications/{application_id}/status")
def update_application_status(application_id: int, status_update: dict):
    return send_request("PUT", f"/api/applications/{application_id}/status", json=status_update)
