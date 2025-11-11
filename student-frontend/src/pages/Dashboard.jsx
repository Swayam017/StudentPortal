import { useEffect, useState } from "react";
import api from "../services/api";
import Sidebar from "../components/sidebar";
import { Link } from "react-router-dom";

export default function Dashboard(){
  const [data,setData] = useState(null);
  const [loading,setLoading] = useState(true);

  useEffect(()=>{
    const sid = localStorage.getItem("studentId");
    setLoading(true);
    api.get(`/dashboard/${sid}`)
      .then(res => setData(res.data))
      .catch(err => console.error("Dashboard error", err))
      .finally(()=>setLoading(false));
  },[]);

  if(loading) return <h2 style={{padding:20}}>Loading Dashboard...</h2>;
  if(!data) return <h2 style={{padding:20}}>No data</h2>;

  return (
    <div className="app-wrap">
      <Sidebar />
      <div className="main">
        <div className="header">
          <h1>Welcome, {data.studentName}</h1>
          <div className="controls">
            <button className="btn" onClick={()=>alert('Join Class (not implemented)')}>Join Class</button>
            <button className="btn secondary" onClick={()=>alert('View Notes (not implemented)')}>View Notes</button>
          </div>
        </div>

        <div className="grid">
          <div className="card">
            <h3>Weekly Study Hours</h3>
            <div className="value">{data.weeklyStudyHours ?? 0} hrs</div>
          </div>

          <div className="card">
            <h3>Completed Courses</h3>
            <div className="value">{data.completedCourses ?? 0}</div>
          </div>

          <div className="card">
            <h3>Ongoing Courses</h3>
            <div className="value">{data.ongoingCourses ?? 0}</div>
          </div>

          <div className="card">
            <h3>Attendance</h3>
            <div className="value">{Math.round((data.attendancePercent ?? 0)*100)/100}%</div>
          </div>
        </div>

        <div style={{display:'grid',gridTemplateColumns:'1fr 360px',gap:18}}>
          <div className="card">
            <h3>Courses progress</h3>
            {data.progress?.length === 0 && <div className="footer-note">No courses yet</div>}
            {data.progress?.map((c,idx)=>(
              <div key={idx} className="course">
                <div className="meta">
                  <strong>{c.courseName || c.title || `Course ${idx+1}`}</strong>
                  <div className="progress"><span style={{width: `${(c.progressPercent||0)}%`}}/></div>
                </div>
                <div style={{minWidth:60,textAlign:'right'}}>{Math.round((c.progressPercent||0))}%</div>
              </div>
            ))}
            <div style={{marginTop:10}}>
              <Link to="/courses" className="link">Go to Courses →</Link>
            </div>
          </div>

          <div className="card">
            <h3>Study trend (last 7 days)</h3>
            <div style={{height:160,display:'flex',alignItems:'center',justifyContent:'center',color:'#6b7280'}}>
              {/* placeholder - you can add chart.js here */}
              <div>Chart will go here</div>
            </div>

            <h3 style={{marginTop:18}}>Next classes</h3>
            {data.upcomingClasses?.length === 0 && <div className="footer-note">No upcoming classes</div>}
            {data.upcomingClasses?.slice(0,5).map((c,i)=>(
              <div key={i} style={{marginTop:8}}>
                <div style={{fontWeight:600}}>{c.title || 'Class'}</div>
                <div style={{color:'#6b7280'}}>{new Date(c.classTime).toLocaleString()}</div>
              </div>
            ))}
          </div>
        </div>

      </div>
    </div>
  );
}
