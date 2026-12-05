// Страница управления задачами: объединяет форму отправки команды и список задач.

import { CommandSenderCard } from '../features/tasks/components/CommandSenderCard';
import { TasksTable } from '../features/tasks/components/TasksTable';

export function TasksPage() {
  return (
    <main>
      <h1>Управление сервером</h1>
      <CommandSenderCard />
      <section>
        <h2>Очередь задач</h2>
        <TasksTable />
      </section>
    </main>
  );
}