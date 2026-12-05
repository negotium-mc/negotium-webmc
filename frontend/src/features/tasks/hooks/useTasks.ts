// Хуки TanStack Query для модуля задач: периодически опрашивают список задач
// и отправляют новые задачи с последующим обновлением кэша списка.

import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { createTask, getTasks } from '../api/tasksApi';
import type { CreateTaskRequest } from '../../../shared/types/api';

const TASKS_QUERY_KEY = ['tasks'] as const;

export function useTasksList() {
  return useQuery({
    queryKey: TASKS_QUERY_KEY,
    queryFn: getTasks,
    refetchInterval: 2000,
  });
}

export function useCreateTask() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (payload: CreateTaskRequest) => createTask(payload),
    onSuccess: () => {
      void queryClient.invalidateQueries({ queryKey: TASKS_QUERY_KEY });
    },
  });
}