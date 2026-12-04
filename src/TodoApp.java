import java.util.*;

class Task {
    String name;
    int priority; // 1 = High, 2 = Medium, 3 = Low

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    public String toString() {
        String p = priority == 1 ? "High" : priority == 2 ? "Medium" : "Low";
        return "[" + p + "] " + name;
    }
}

public class TodoApp {
    static LinkedList<Task> tasks = new LinkedList<>();
    static Stack<Task> undoStack = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- TO-DO APP ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Undo Delete");
            System.out.println("5. Sort by Priority");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Task name: ");
                String name = sc.nextLine();
                System.out.print("Priority (1-High, 2-Medium, 3-Low): ");
                int pri = sc.nextInt();
                tasks.add(new Task(name, pri));
                System.out.println("Added!");
            } else if (choice == 2) {
                if (tasks.isEmpty()) System.out.println("No tasks yet!");
                else for (int i = 0; i < tasks.size(); i++)
                    System.out.println((i+1) + ". " + tasks.get(i));
            } else if (choice == 3) {
                System.out.print("Task number to delete: ");
                int n = sc.nextInt();
                Task removed = tasks.remove(n-1);
                undoStack.push(removed);
                System.out.println("Deleted: " + removed);
            } else if (choice == 4) {
                if (undoStack.isEmpty()) System.out.println("Nothing to undo!");
                else {
                    Task back = undoStack.pop();
                    tasks.add(back);
                    System.out.println("Undo Done: " + back);
                }
            } else if (choice == 5) {
                tasks.sort((a, b) -> a.priority - b.priority);
                System.out.println("Sorted by Priority!");
            } else if (choice == 6) {
                break;
            }
        }
    }

}
