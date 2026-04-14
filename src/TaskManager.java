import java.util.ArrayList;
import java.io.*;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        tasks.add(new Task(title));
        System.out.println("✅ Task added successfully!");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("⚠️ No tasks available.");
            return;
        }

        System.out.println("\n📋 Your Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public void deleteTask(int index) {
        if (index >= 1 && index <= tasks.size()) {
            tasks.remove(index - 1);
            System.out.println("🗑️ Task deleted successfully!");
        } else {
            System.out.println("❌ Invalid choice!");
        }
    }

    public void markTaskCompleted(int index) {
        if (index >= 1 && index <= tasks.size()) {
            tasks.get(index - 1).markCompleted();
            System.out.println("✔️ Task marked as completed!");
        } else {
            System.out.println("❌ Invalid choice!");
        }
    }

    // 💾 SAVE
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt"))) {
            for (Task task : tasks) {
                writer.write(task.getTitle() + "," + task.isCompleted());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error saving file.");
        }
    }

    // 📂 LOAD
    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("tasks.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Task task = new Task(parts[0]);
                if (Boolean.parseBoolean(parts[1])) {
                    task.markCompleted();
                }
                tasks.add(task);
            }
        } catch (IOException e) {
            System.out.println("📂 No previous tasks found. Starting fresh!");
        }
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}