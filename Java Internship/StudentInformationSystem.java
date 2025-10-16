import java.util.*;
class StudentInformationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students : ");
        int num = sc.nextInt();
        String[] name = new String[num];
        int[] age = new int[num];
        String[] grade = new String[num];
        for(int i = 0; i < num; i++) {
            System.out.println("Enter the details of student "+(i+1)+" : ");
            System.out.print("Name : ");
            name[i] = sc.next();
            System.out.print("Age : ");
            age[i] = sc.nextInt();
            System.out.print("Grade : ");
            grade[i] = sc.next();
        }
        System.out.println("\n===== STUDENT INFORMATION =====");
        System.out.printf("%-20s %-10s %-10s%n", "Name", "Age", "Grade");
        System.out.println("----------------------------------------");
        for (int i = 0; i < num; i++) {
            System.out.printf("%-20s %-10d %-10s%n", name[i], age[i], grade[i]);
        }
        sc.close();
    }
}