// Компонент списка задач: подписывается на query списка задач и выводит их статус,
// тип, параметры и результат выполнения.

import { useTasksList } from '../hooks/useTasks';

export function TasksTable() {
  const { data: tasks, isLoading, isError, error } = useTasksList();

  if (isLoading) {
    return <p>Загрузка задач...</p>;
  }

  if (isError) {
    return <p role="alert">Ошибка загрузки задач: {error.message}</p>;
  }

  if (!tasks || tasks.length === 0) {
    return <p>Задач пока нет.</p>;
  }

  return (
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Тип</th>
          <th>Payload</th>
          <th>Статус</th>
          <th>Результат</th>
        </tr>
      </thead>
      <tbody>
        {tasks.map((task) => (
          <tr key={task.id}>
            <td>{task.id}</td>
            <td>{task.type}</td>
            <td>{JSON.stringify(task.payload)}</td>
            <td>{task.status}</td>
            <td>{task.resultMessage ?? '—'}</td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}