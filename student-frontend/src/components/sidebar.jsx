import { NavLink, useNavigate } from "react-router-dom";
import { FaHome, FaBook, FaUser, FaSignOutAlt } from "react-icons/fa";

export default function Sidebar(){
  const nav = useNavigate();
  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("studentId");
    nav("/login", { replace:true });
  };

  return (
    <aside className="sidebar">
      <div className="brand">Student Panel</div>

      <nav>
        <NavLink to="/dashboard" className={({isActive})=> "nav-link "+(isActive? "active": "")}><FaHome/> Dashboard</NavLink>
        <NavLink to="/courses" className={({isActive})=> "nav-link "+(isActive? "active": "")}><FaBook/> Courses</NavLink>
        <NavLink to="/profile" className={({isActive})=> "nav-link "+(isActive? "active": "")}><FaUser/> Profile</NavLink>
        <div className="nav-link" onClick={logout} style={{cursor:'pointer'}}><FaSignOutAlt/> Logout</div>
      </nav>
    </aside>
  );
}
