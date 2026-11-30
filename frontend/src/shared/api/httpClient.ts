// Единый HTTP-клиент для запросов к бэкенду: подставляет базовый URL (или работает
// через Vite proxy на /api) и превращает неуспешные HTTP-ответы в понятные ошибки.

import type { ApiErrorResponse } from '../types/api';

const BASE_URL = import.meta.env.VITE_API_BASE_URL ?? '';

export async function apiRequest<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(`${BASE_URL}${path}`, {
    ...init,
    headers: {
      'Content-Type': 'application/json',
      ...(init?.headers ?? {}),
    },
  });

  if (!response.ok) {
    let errorMessage = `HTTP ${response.status} ${response.statusText}`;
    try {
      const data = (await response.json()) as ApiErrorResponse;
      if (data.message) {
        errorMessage = data.message;
      }
    } catch {
      // Тело ответа может быть пустым или не в формате JSON
    }
    throw new Error(errorMessage);
  }

  if (response.status === 204) {
    return undefined as T;
  }

  return (await response.json()) as T;
}