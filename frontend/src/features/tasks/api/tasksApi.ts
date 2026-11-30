// Функции сетевого слоя модуля задач: отправка новой задачи на создание
// и получение списка задач для отображения актуальных статусов.

import { apiRequest } from '../../../shared/api/httpClient';
import type { CreateTaskRequest, Task } from '../../../shared/types/api';

export async function createTask(payload: CreateTaskRequest): Promise<Task> {
  return apiRequest<Task>('/api/v1/client/tasks', {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

export async function getTasks(): Promise<Task[]> {
  const response = await apiRequest<Task[] | { tasks: Task[] }>('/api/v1/client/tasks');
  return Array.isArray(response) ? response : response.tasks;
}