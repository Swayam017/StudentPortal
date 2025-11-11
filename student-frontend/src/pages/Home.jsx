import { Link } from "react-router-dom";

export default function Home(){
  return (
    <div style={{padding:40}}>
      <h1 style={{fontSize:34}}>Welcome to Study Dashboard</h1>
      <p style={{color:'#374151',maxWidth:700}}>A simple productivity analytics dashboard for students — track study hours, attendance, courses and progress.</p>

      <div style={{marginTop:24}}>
        <Link to="/login" className="btn" style={{marginRight:10}}>Login</Link>
        <Link to="/register" className="btn secondary">Register</Link>
      </div>
    </div>
  );
}
