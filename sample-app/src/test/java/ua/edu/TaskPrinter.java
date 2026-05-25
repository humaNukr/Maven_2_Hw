package ua.edu;

import java.util.List;

public class TaskPrinter {

    public void printAll(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    public void printSummary(TaskManager manager) {
        System.out.println("--- Summary ---");
        System.out.println("TODO:        " + manager.getByStatus(TaskStatus.TODO).size());
        System.out.println("IN_PROGRESS: " + manager.getByStatus(TaskStatus.IN_PROGRESS).size());
        System.out.println("DONE:        " + manager.getByStatus(TaskStatus.DONE).size());
    }
}