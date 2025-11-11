import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import { useEffect } from "react";


export default function Login(){
  const [username,setUsername] = useState("");
  const [password,setPassword] = useState("");
  const [error,setError] = useState(null);
  const nav = useNavigate();

  useEffect(() => {
  localStorage.removeItem("token");
  localStorage.removeItem("studentId");
}, []);

  const submit = async (e) => {
    e.preventDefault();
    setError(null);
    try{
      const res = await api.post('/auth/login', { username, password });
      const { token, studentId } = res.data;
      localStorage.setItem("token", token);
      localStorage.setItem("studentId", String(studentId));
      nav("/dashboard");
    }catch(err){
      setError(err.response?.data || "Login failed");
    }
  };

  return (
    <div className="main">
      <div className="form-card">
        <h2>Student Login</h2>
        <p className="footer-note">Use email as username</p>

        <form onSubmit={submit}>
          <label className="label">Username (email)</label>
          <input className="input" value={username} onChange={e=>setUsername(e.target.value)} />

          <label className="label">Password</label>
          <input className="input" type="password" value={password} onChange={e=>setPassword(e.target.value)} />

          {error && <div style={{color:'red',marginTop:8}}>{error.error || error}</div>}


          <div style={{marginTop:14,display:'flex',gap:10}}>
            <button className="btn" type="submit">Login</button>
            <button type="button" className="btn secondary" onClick={()=>nav('/register')}>Register</button>
          </div>
        </form>

        <div className="footer-note">Don't have an account? <span className="link" onClick={()=>nav('/register')}>Register</span></div>
      </div>
    </div>
  );
}
