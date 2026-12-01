// Перечисление возможных статусов задачи в очереди между сайтом, бэкендом и модом.

package com.negotium.mcplatform.task.model;

public enum TaskStatus {
    PENDING,
    IN_PROGRESS,
    COMPLETED,
    FAILED
}