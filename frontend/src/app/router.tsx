// Конфигурация маршрутов приложения через React Router.

import { BrowserRouter, Route, Routes } from 'react-router-dom';
import { TasksPage } from '../pages/TasksPage';

export function AppRouter() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<TasksPage />} />
      </Routes>
    </BrowserRouter>
  );
}