import java.util.Scanner;
public class lab2_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numStudents = 2;

        // สร้าง Array สำหรับเก็บ Object ของ Student
        Student[] students = new Student[numStudents];
        for (int i = 0; i < numStudents; i++) {
            System.out.println(">>> Input Data for Student " + (i + 1));

            System.out.print("Enter ID : ");
            int id = input.nextInt();
            input.nextLine(); // Clear buffer
            System.out.print("Enter Firstname : ");
            String fname = input.nextLine();

            System.out.print("Enter Lastname : ");
            String lname = input.nextLine();
            System.out.print("Enter Midterm score : ");
            int mid = input.nextInt();

            System.out.print("Enter Final score : ");
            int fin = input.nextInt();

            System.out.print("Enter Homework score : ");
            int hw = input.nextInt();
            input.nextLine(); // Clear buffer
            // สร้าง Object ใหม่แล้วเก็บลงใน Array
            students[i] = new Student(id, fname, lname, mid, fin, hw);
            System.out.println("------------------------------------------");
        }
        // แสดงผลลัพธ์โดยการเรียก Method จากใน Object
        System.out.println("\n=============== GRADE REPORT ===============");
        for (int i = 0; i < numStudents; i++) {
            students[i].displayInfo(i);
        }
    }
}
