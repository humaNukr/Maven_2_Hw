package ua.edu;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title) {
        Task task = new Task(nextId++, title);
        tasks.add(task);
        return task;
    }

    public boolean updateStatus(int id, TaskStatus status) {
        Optional<Task> task = findById(id);
        task.ifPresent(t -> t.setStatus(status));
        return task.isPresent();
    }

    public List<Task> getAll() { return tasks; }

    public List<Task> getByStatus(TaskStatus status) {
        return tasks.stream()
                .filter(t -> t.getStatus() == status)
                .toList();
    }

    private Optional<Task> findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }
}