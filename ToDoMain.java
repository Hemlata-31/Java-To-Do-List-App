import java.util.Scanner;
public class ToDoMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ToDoList toDoList = new ToDoList();
        int choice;

        do {
            System.out.println("\n--- To-Do List Menu ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Complete");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter task description: ");
                    String description = sc.nextLine();
                    toDoList.addTask(description);
                    break;
                case 2:
                    toDoList.viewTasks();
                    break;
                case 3:
                    System.out.print("Enter the number of the task to mark complete: ");
                    int completeIndex = sc.nextInt() - 1; 
                    toDoList.markTaskComplete(completeIndex);
                    break;
                case 4:
                    System.out.print("Enter the number of the task to delete: ");
                    int deleteIndex = sc.nextInt() - 1; 
                    toDoList.deleteTask(deleteIndex);
                    break;
                case 5:
                    System.out.println("Exiting To-Do List application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}