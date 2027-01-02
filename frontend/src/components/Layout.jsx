import { Outlet } from 'react-router-dom';
import Sidebar from './Sidebar';
import './Layout.css';

function Layout({ children }) {
  return (
    <div className="layout">
      <Sidebar />
      <main className="layout-main">{children || <Outlet />}</main>
    </div>
  );
}

export default Layout;
