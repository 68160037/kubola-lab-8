import java.util.Scanner;
public class lab3_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // สร้าง Array ที่เก็บ "วัตถุ" (Student Objects)
        Student[] students = new Student[10];

        System.out.println("This program to compute grade (OOP Style)");
        for (int i = 0; i < 10; i++) {
            System.out.println("Student " + (i + 1));
            System.out.print("Enter ID : ");
            int id = input.nextInt();
            input.nextLine(); // ล้าง buffer

            System.out.print("Enter Firstname : ");
            String fname = input.nextLine();
            System.out.print("Enter Lastname : ");
            String lname = input.nextLine();
            System.out.print("Enter Midterm score [30] : ");
            int mid = input.nextInt();
            System.out.print("Enter Final score [30] : ");
            int f = input.nextInt();
            System.out.print("Enter Homework score [40]: ");
            int h = input.nextInt();
            // สร้าง Object ใหม่แล้วเก็บลงใน Array
            students[i] = new Student(id, fname, lname, mid, f, h);
            System.out.println("--------------------------------------");
        }
        // แสดงผลรายงาน
        System.out.println("\n======= ALL STUDENT REPORTS =======");
        for (int i = 0; i < 10; i++) {
            students[i].printReport(i + 1);
        }
    }
}
