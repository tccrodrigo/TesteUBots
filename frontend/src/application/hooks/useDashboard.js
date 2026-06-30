import { useState, useEffect, useCallback } from 'react';
import { fetchDashboard } from '../services/dashboardService';
import { createWebSocketClient } from '../../infrastructure/websocketClient';

export function useDashboard() {
  const [dashboard, setDashboard] = useState(null);
  const [connected, setConnected] = useState(false);
  const [loading, setLoading] = useState(true);

  const loadDashboard = useCallback(async () => {
    try {
      const data = await fetchDashboard();
      setDashboard(data);
    } catch (err) {
      console.error('Erro ao carregar dashboard:', err);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    loadDashboard();

    const client = createWebSocketClient((data) => {
      setDashboard(data);
    });

    client.onConnect = () => {
      setConnected(true);
      client.subscribe('/topic/dashboard', (message) => {
        setDashboard(JSON.parse(message.body));
      });
    };

    client.onStompError = () => setConnected(false);
    client.onWebSocketClose = () => setConnected(false);
    client.onDisconnect = () => setConnected(false);

    client.activate();

    return () => {
      client.deactivate();
    };
  }, [loadDashboard]);

  return { dashboard, connected, loading, reload: loadDashboard };
}
