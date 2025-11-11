// src/pages/Profile.jsx
import { useEffect, useState } from "react";
import api from "../services/api"; // your axios wrapper
import Sidebar from "../components/sidebar";

export default function Profile() {
  const [student, setStudent] = useState(null);
  const [editing, setEditing] = useState(false);
  const [form, setForm] = useState({ name: "", email: "", phone: "", address: "" });

  useEffect(() => {
    const sid = localStorage.getItem("studentId");
    if (!sid) return;
    api.get(`/students/${sid}`)
      .then(res => {
        setStudent(res.data);
        setForm({
          name: res.data.name || "",
          email: res.data.email || "",
          phone: res.data.phone || "",
          address: res.data.address || ""
        });
      })
      .catch(err => console.error("profile load error", err));
  }, []);

  if (!student) return <div style={{padding:20}}>Loading profile...</div>;

  const onChange = (k, v) => setForm(prev => ({ ...prev, [k]: v }));

  const save = () => {
    const sid = localStorage.getItem("studentId");
    api.put(`/students/${sid}`, form)
      .then(res => {
        setStudent(res.data);
        setEditing(false);
        alert("Profile saved");
      })
      .catch(err => {
        console.error("save err", err);
        alert("Failed to save");
      });
  };

  return (
    <div style={{ display: "flex" }}>
      <Sidebar />
      <main style={{ marginLeft: 250, padding: 28 }}>
        <h1>Profile</h1>

        <div style={{
          width: 520, padding: 20, borderRadius: 10,
          background: "#fff", boxShadow: "0 6px 18px rgba(20,20,40,0.06)"
        }}>
          <label style={{ display: "block", marginBottom: 8 }}>Full name</label>
          <input
            value={form.name}
            onChange={e => onChange("name", e.target.value)}
            disabled={!editing}
            style={{ width: "100%", padding: "10px 12px", borderRadius: 8, marginBottom: 12 }}
          />

          <label style={{ display: "block", marginBottom: 8 }}>Email</label>
          <input
            value={form.email}
            onChange={e => onChange("email", e.target.value)}
            disabled={!editing}
            style={{ width: "100%", padding: "10px 12px", borderRadius: 8, marginBottom: 12 }}
          />

          <label style={{ display: "block", marginBottom: 8 }}>Phone</label>
          <input
            value={form.phone}
            onChange={e => onChange("phone", e.target.value)}
            disabled={!editing}
            style={{ width: "100%", padding: "10px 12px", borderRadius: 8, marginBottom: 12 }}
          />

          <label style={{ display: "block", marginBottom: 8 }}>Address</label>
          <textarea
            value={form.address}
            onChange={e => onChange("address", e.target.value)}
            disabled={!editing}
            style={{ width: "100%", padding: "10px 12px", borderRadius: 8, marginBottom: 12, minHeight: 80 }}
          />

          <div style={{ display: "flex", gap: 10 }}>
            {editing ? (
              <>
                <button onClick={save} style={{ background: "#6B46C1", color: "#fff", padding: "8px 14px", borderRadius: 8 }}>Save</button>
                <button onClick={() => { setEditing(false); setForm({ name: student.name || "", email: student.email || "", phone: student.phone || "", address: student.address || "" }) }}>Cancel</button>
              </>
            ) : (
              <button onClick={() => setEditing(true)} style={{ background: "#6B46C1", color: "#fff", padding: "8px 14px", borderRadius: 8 }}>Edit</button>
            )}
          </div>
        </div>
      </main>
    </div>
  );
}
