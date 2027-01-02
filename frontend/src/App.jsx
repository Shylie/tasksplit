import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import Layout from './components/Layout';
import Login from './pages/Login';
import Register from './pages/Register';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route element={<Layout />}>
          <Route path="/dashboard" element={<div></div>} />
          <Route path="/tasks" element={<div></div>} />
          <Route path="/notes" element={<div></div>} />
          <Route path="/checklist" element={<div></div>} />
          <Route path="/workareas" element={<div></div>} />
          <Route path="/profile" element={<div></div>} />
        </Route>
        <Route path="*" element={<Navigate to="/login" replace />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
