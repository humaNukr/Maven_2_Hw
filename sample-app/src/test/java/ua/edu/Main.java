package ua.edu;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        TaskPrinter printer = new TaskPrinter();

        manager.addTask("Set up Maven project");
        manager.addTask("Write plugin logic");
        manager.addTask("Test the plugin");
        manager.addTask("Push to GitHub");
        manager.addTask("Submit homework");

        manager.updateStatus(1, TaskStatus.DONE);
        manager.updateStatus(2, TaskStatus.DONE);
        manager.updateStatus(3, TaskStatus.IN_PROGRESS);

        System.out.println("=== All Tasks ===");
        printer.printAll(manager.getAll());
        System.out.println();
        printer.printSummary(manager);
    }
}