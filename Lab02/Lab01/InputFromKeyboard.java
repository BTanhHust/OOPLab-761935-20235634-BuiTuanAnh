import java.util.Scanner;

public class InputFromKeyboard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập tên
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Nhập tuổi
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Nhập điểm trung bình
        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();

        // In kết quả
        System.out.println("\n--- Your Information ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);

        scanner.close();
    }
}