import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        // 📂 Load saved tasks
        manager.loadFromFile();

        while (true) {
            System.out.println("\n==== 📝 TO-DO LIST ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Mark Task Completed");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String task = scanner.nextLine();
                    manager.addTask(task);
                    break;

                case 2:
                    manager.viewTasks();
                    break;

                case 3:
                    if (manager.isEmpty()) {
                        System.out.println("⚠️ No tasks to delete!");
                        break;
                    }
                    manager.viewTasks();
                    System.out.print("Enter task number to delete: ");
                    int del = scanner.nextInt();
                    manager.deleteTask(del);
                    break;

                case 4:
                    if (manager.isEmpty()) {
                        System.out.println("⚠️ No tasks to mark!");
                        break;
                    }
                    manager.viewTasks();
                    System.out.print("Enter task number to mark completed: ");
                    int comp = scanner.nextInt();
                    manager.markTaskCompleted(comp);
                    break;

                case 5:
                    // 💾 Save before exit
                    manager.saveToFile();
                    System.out.println("💾 Tasks saved. Goodbye!");
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}