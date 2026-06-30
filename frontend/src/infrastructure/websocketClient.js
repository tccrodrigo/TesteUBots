import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

const wsUrl = import.meta.env.VITE_WS_URL || '/ws';

export function createWebSocketClient(onMessage) {
  const client = new Client({
    webSocketFactory: () => new SockJS(wsUrl),
    reconnectDelay: 3000,
    onConnect: () => {
      client.subscribe('/topic/dashboard', (message) => {
        if (onMessage) {
          onMessage(JSON.parse(message.body));
        }
      });
    }
  });
  return client;
}
