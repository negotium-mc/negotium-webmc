// Компонент формы отправки команды: хранит текст команды, вызывает мутацию создания задачи
// и отображает состояние отправки или ошибку.

import { useState, type FormEvent } from 'react';
import { useCreateTask } from '../hooks/useTasks';

export function CommandSenderCard() {
  const [command, setCommand] = useState('say Привет с сайта!');
  const createTaskMutation = useCreateTask();

  const handleSubmit = (event: FormEvent) => {
    event.preventDefault();
    const trimmed = command.trim();
    if (!trimmed) return;

    createTaskMutation.mutate({
      type: 'RUN_COMMAND',
      payload: { command: trimmed },
    });
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        value={command}
        onChange={(e) => setCommand(e.target.value)}
        placeholder="Например: say Привет!"
        disabled={createTaskMutation.isPending}
      />
      <button type="submit" disabled={createTaskMutation.isPending}>
        {createTaskMutation.isPending ? 'Отправка...' : 'Отправить'}
      </button>
      {createTaskMutation.isError && (
        <p role="alert">{createTaskMutation.error.message}</p>
      )}
    </form>
  );
}