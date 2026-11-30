// Описывает типы данных API-контракта (модель задачи, статусы, payload и формат ошибок)
// для безопасной работы запросов и компонентов на TypeScript.

export type TaskStatus = 'PENDING' | 'IN_PROGRESS' | 'COMPLETED' | 'FAILED';

export interface RunCommandPayload {
  command: string;
}

export interface Task {
  id: string;
  type: string;
  payload: Record<string, unknown>;
  status: TaskStatus;
  resultMessage: string | null;
  createdAt: string;
}

export interface CreateTaskRequest {
  type: 'RUN_COMMAND';
  payload: RunCommandPayload;
}

export interface ApiErrorResponse {
  code?: string;
  message?: string;
  timestamp?: string;
}