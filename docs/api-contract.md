# API Contract (v1 — Walking Skeleton)

- Базовый префикс для всех эндпоинтов: `/api/v1`.
- Формат данных: `application/json` (UTF-8).
- Идентификаторы (`id`): UUID в нижнем регистре.
- Даты и время: строки в формате ISO-8601 (UTC), например `2026-11-30T15:00:00Z`.

> На первом этапе авторизация (JWT и Bearer `server-token`) отключена для быстрой проверки сквозной связки. Будет добавлена на следующем этапе.

---

## Модель задачи (`Task`)

* `id` (`string`, UUID) — уникальный идентификатор задачи.
* `type` (`string`) — тип задачи. На первом шаге используется `"RUN_COMMAND"`.
* `payload` (`object`) — параметры, зависящие от `type`.
* `status` (`string`) — текущий статус задачи:
  * `"PENDING"` — создана, ожидает выдачи серверу Minecraft;
  * `"IN_PROGRESS"` — выдана моду, выполняется;
  * `"COMPLETED"` — успешно выполнена;
  * `"FAILED"` — завершилась с ошибкой.
* `resultMessage` (`string | null`) — лог выполнения или текст ошибки от мода.
* `createdAt` (`string`, ISO-8601) — время создания задачи.

### Тип задачи: `RUN_COMMAND`

Выполняет консольную команду на сервере Minecraft от имени консоли/источника команд сервера.

```json
{
  "command": "say Привет с сайта!"
}
```

---

## Эндпоинты

### 1. Создать задачу (Frontend -> Backend)

`POST /api/v1/client/tasks`

**Тело запроса:**

```json
{
  "type": "RUN_COMMAND",
  "payload": {
    "command": "say Привет с сайта!"
  }
}

```

**Ответ `201 Created`:**

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "type": "RUN_COMMAND",
  "payload": {
    "command": "say Привет с сайта!"
  },
  "status": "PENDING",
  "resultMessage": null,
  "createdAt": "2026-11-30T15:00:00Z"
}

```

---

### 2. Получить задачи для выполнения (Fabric Mod -> Backend)

`GET /api/v1/servers/tasks`

Сервер опрашивает этот эндпоинт (например, раз в 3–5 секунд). Бэкенд выбирает порцию задач со статусом `"PENDING"`, переводит их в `"IN_PROGRESS"` и возвращает в ответе.

**Ответ `200 OK`:**

```json
{
  "tasks": [
    {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "type": "RUN_COMMAND",
      "payload": {
        "command": "say Привет с сайта!"
      },
      "status": "IN_PROGRESS",
      "resultMessage": null,
      "createdAt": "2026-11-30T15:00:00Z"
    }
  ]
}
```

Если задач нет, возвращается `200 OK` с пустым массивом `{"tasks": []}`.

---

### 3. Отправить результат выполнения задачи (Fabric Mod -> Backend)

`POST /api/v1/servers/tasks/{id}/result`

**Тело запроса:**

```json
{
  "status": "COMPLETED",
  "message": "Команда выполнена"
}
```

*(При ошибке: `"status": "FAILED"` и описание причины в `"message"`.)*

**Ответ `200 OK`:**

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "status": "COMPLETED",
  "resultMessage": "Команда выполнена"
}
```

---

## Стандартный формат ошибок

Для ответов `400 Bad Request`, `404 Not Found`, `500 Internal Server Error`:

```json
{
  "code": "VALIDATION_ERROR",
  "message": "Поле payload.command не должно быть пустым",
  "timestamp": "2026-11-30T15:00:05Z"
}
```