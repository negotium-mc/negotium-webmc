package com.negotium.webmc.project.service;

import com.negotium.webmc.project.model.Project;
import com.negotium.webmc.project.model.ProjectStatus;
import com.negotium.webmc.project.model.Task;
import com.negotium.webmc.project.model.TaskStatus;
import com.negotium.webmc.project.repository.PlayerDoneTasksProjection;
import com.negotium.webmc.project.repository.ProjectRepository;
import com.negotium.webmc.project.repository.TaskRepository;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public ProjectService(
            ProjectRepository projectRepository,
            TaskRepository taskRepository,
            UserRepository userRepository
    ) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Project createProject(String title, String description, Long creatorId) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Field title must not be empty");
        }
        if (creatorId == null) {
            throw new IllegalArgumentException("Field creatorId must not be null");
        }

        User creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + creatorId));

        Project project = new Project();
        project.setTitle(title.trim());
        project.setDescription(description);
        project.setStatus(ProjectStatus.NOT_COMPLETED);
        project.setCreatedBy(creator);
        project.setCompletedAt(null);
        return projectRepository.save(project);
    }

    @Transactional
    public Project updateProjectStatus(Long projectId, ProjectStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Field status must not be null");
        }

        int updated = projectRepository.updateStatus(projectId, status.getDbValue());
        if (updated == 0) {
            throw new NoSuchElementException("Project not found: " + projectId);
        }

        return projectRepository.findById(projectId)
                .orElseThrow(() -> new NoSuchElementException("Project not found: " + projectId));
    }

    @Transactional
    public Task addTask(Long projectId, String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Field description must not be empty");
        }

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NoSuchElementException("Project not found: " + projectId));

        Task task = new Task();
        task.setProject(project);
        task.setDescription(description);
        task.setStatus(TaskStatus.TODO);
        return taskRepository.save(task);
    }

    @Transactional
    public Task assignTask(Long taskId, Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("Field userId must not be null");
        }

        userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + userId));

        int updated = taskRepository.assignUser(taskId, userId);
        if (updated == 0) {
            throw new NoSuchElementException("Task not found: " + taskId);
        }

        return taskRepository.findById(taskId)
                .orElseThrow(() -> new NoSuchElementException("Task not found: " + taskId));
    }

    @Transactional
    public Task updateTaskStatus(Long taskId, TaskStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Field status must not be null");
        }

        int updated = taskRepository.updateStatus(taskId, status.getDbValue());
        if (updated == 0) {
            throw new NoSuchElementException("Task not found: " + taskId);
        }

        return taskRepository.findById(taskId)
                .orElseThrow(() -> new NoSuchElementException("Task not found: " + taskId));
    }

    @Transactional(readOnly = true)
    public List<PlayerDoneTasksProjection> getTopPlayers(int topN) {
        if (topN <= 0) {
            throw new IllegalArgumentException("Field topN must be positive");
        }
        return taskRepository.findTopPlayersByDoneTasks(topN);
    }
}
