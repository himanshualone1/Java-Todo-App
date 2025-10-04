import java.util.ArrayList;
import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        boolean isTrue = true;
        while (isTrue) {
            System.out.println("-----Menu------");
            System.out.println("1: ---Add Task---");
            System.out.println("2: ---View task");
            System.out.println("3: ---Remove task");
            System.out.println("4: Exit");
            System.out.println("----------------------");
            System.out.print("Enter the Task Which You Want to Perform :");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Task =");
                    String task = sc.nextLine();
                    tasks.add(task);
                    System.out.println("✅ Task Added Successfully!");
                    break;

                case 2:
                    if (tasks.size() == 0) {
                        System.out.println("⚠️ List is Empty, Please Add Tasks!");

                    } else {
                        System.out.println("📌 Your Tasks:");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + "." + tasks.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter the task number to delete:");
                    int index = sc.nextInt();
                    index = index - 1;
                    if (index < 0 || index >= tasks.size()) {
                        System.out.println("❌ Invalid Task Number!");
                    } else {
                        tasks.remove(index);
                        System.out.println("🗑 Task Deleted Successfully!");
                    }
                    break;
                case 4:
                    isTrue = false;
                    System.out.println("👋 Thank You for Using!");
                    break;
                default:
                    System.out.println("❌ Invalid Choice! Please Try Again.");
            }

        }
    }
}