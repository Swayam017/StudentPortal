import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

export default function Register() {

  const [name, setName] = useState("");
  const [email, setEmail] = useState("");    // <-- instead of username
  const [password, setPassword] = useState("");
  const [phone, setPhone] = useState("");    // <-- NEW
  const [address, setAddress] = useState(""); // <-- NEW

  const [error, setError] = useState(null);
  const nav = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    setError(null);

    try {
      const res = await api.post("/auth/register", {
        name,
        email,
        phone,
        address,
        password
      });

      // auto login after register
      const login = await api.post("/auth/login", { email, password });
      localStorage.setItem("token", login.data.token);
      localStorage.setItem("studentId", login.data.studentId);

      nav("/dashboard");

    } catch (err) {
      setError(err.response?.data || "Registration failed");
    }
  };

  return (
    <div className="main">
      <div className="form-card">
        <h2>Create an account</h2>
        
        <form onSubmit={submit}>
          <label className="label">Full Name</label>
          <input className="input" value={name} onChange={(e) => setName(e.target.value)} />

          <label className="label">Email</label>
          <input className="input" value={email} onChange={(e) => setEmail(e.target.value)} />

          <label className="label">Phone</label>
          <input className="input" value={phone} onChange={(e) => setPhone(e.target.value)} />

          <label className="label">Address</label>
          <input className="input" value={address} onChange={(e) => setAddress(e.target.value)} />

          <label className="label">Password</label>
          <input className="input" type="password" value={password} onChange={(e) => setPassword(e.target.value)} />

          {error && <div style={{ color: "red", marginTop: 8 }}>{String(error)}</div>}

          <div style={{ marginTop: 14 }}>
            <button className="btn" type="submit">Register</button>
          </div>
        </form>
      </div>
    </div>
  );
}
