import { Link, useNavigate } from "react-router-dom";
import { useState } from "react";
import API from "../sevices/api";

const emptyLogin = {
    email: "",
    password: ""
};

function Login() {

    const [form, setForm] = useState(emptyLogin);
    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    const handleChange = (event) => {
        setForm({
            ...form,
            [event.target.name]: event.target.value
        });
    };

    const handleLogin = async (event) => {
        event.preventDefault();
        setMessage("");

        try {
            const response = await API.post("/login", form);

            if (typeof response.data === "string" && response.data.includes("Invalid")) {
                setMessage("Invalid email or password.");
                return;
            }

            const user = {
                name: form.email.split("@")[0],
                email: form.email,
                role: "USER"
            };

            localStorage.setItem("token", response.data);
            localStorage.setItem("jobPortalUser", JSON.stringify(user));
            navigate("/dashboard");
        } catch (error) {
            setMessage(getErrorMessage(error, "Login failed. Start FastAPI/Spring Boot and try again."));
            console.log(error);
        }
    };

    return (
        <main className="auth-page">
            <section className="auth-card">
                <p className="eyebrow">Job Portal Access</p>
                <h1>Login</h1>
                <p className="hero-copy">
                    Sign in to browse jobs, submit applications, and track your status.
                </p>

                {message && <p className="message">{message}</p>}

                <form className="standalone-auth-form" onSubmit={handleLogin}>
                    <input
                        name="email"
                        value={form.email}
                        onChange={handleChange}
                        placeholder="Email"
                        type="email"
                        required
                    />
                    <input
                        name="password"
                        value={form.password}
                        onChange={handleChange}
                        placeholder="Password"
                        type="password"
                        required
                    />
                    <button className="primary-button" type="submit">
                        Login
                    </button>
                </form>

                <p className="auth-link">
                    New user? <Link to="/register">Create an account</Link>
                </p>
            </section>
        </main>
    );
}

function getErrorMessage(error, fallbackMessage) {
    const detail = error.response?.data?.detail || error.response?.data?.message || error.response?.data;

    if (typeof detail === "string" && detail.trim()) {
        return detail;
    }

    return fallbackMessage;
}

export default Login;
