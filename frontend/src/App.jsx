import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import DashboardPage from './presentation/pages/DashboardPage.jsx';
import SolicitarAtendimentoPage from './presentation/pages/SolicitarAtendimentoPage.jsx';

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to="/solicitar" replace />} />
        <Route path="/solicitar" element={<SolicitarAtendimentoPage />} />
        <Route path="/dashboard" element={<DashboardPage />} />
      </Routes>
    </BrowserRouter>
  );
}
