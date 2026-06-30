import { BrowserRouter, Routes, Route } from 'react-router-dom';
import LandingPage from './presentation/pages/LandingPage.jsx';
import DashboardPage from './presentation/pages/DashboardPage.jsx';
import SolicitarAtendimentoPage from './presentation/pages/SolicitarAtendimentoPage.jsx';

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<LandingPage />} />
        <Route path="/solicitar" element={<SolicitarAtendimentoPage />} />
        <Route path="/dashboard" element={<DashboardPage />} />
      </Routes>
    </BrowserRouter>
  );
}
