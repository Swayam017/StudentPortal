import { useEffect, useState } from "react";
import api from "../services/api";
import Sidebar from "../components/sidebar";

export default function Courses(){
  const [courses,setCourses] = useState([]);

  useEffect(()=>{
    const sid = localStorage.getItem("studentId");
    api.get(`/students/${sid}/courses`)
      .then(r => setCourses(r.data))
      .catch(e => console.error(e));
  },[]);

  return (
    <div className="app-wrap">
      <Sidebar />
      <div className="main">
        <h2>Your Courses</h2>
        {courses.length === 0 && <div className="card">No courses assigned yet.</div>}
        {courses.map((c,i)=>(
          <div className="course" key={i}>
            <div className="meta">
              <strong>{c.title}</strong>
              <div className="progress"><span style={{width:`${c.progressPercent||0}%`}}/></div>
            </div>
            <div style={{minWidth:80,textAlign:'right'}}>{Math.round((c.progressPercent||0))}%</div>
          </div>
        ))}
      </div>
    </div>
  );
}
