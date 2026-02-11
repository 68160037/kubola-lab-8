import java.util.Scanner;
public class lab1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id;
        String firstname;
        String lastname;
        int mid;
        int fin;
        int hw;
        int total;
        char grade;
        System.out.println("This program to compute a grade");
        System.out.print("Enter student id : ");
        id = sc.nextInt();
        System.out.print("Enter First name : ");
        firstname = sc.next();
        System.out.print("Enter Last name : ");
        lastname = sc.next();
        System.out.print("Enter Midterm[30] : ");
        mid = sc.nextInt();
        System.out.print("Enter Final[30] : ");
        fin = sc.nextInt();
        System.out.print("Enter Homework[40] : ");
        hw = sc.nextInt();
        total = mid + fin + hw;
        if(total >= 80 && total <= 100) {
            grade = 'A';
        } else if(total >= 70 && total <= 79) {
            grade = 'B';
        } else if(total >= 60 && total <= 69) {
            grade = 'C';
        } else if(total >= 50 && total <= 59) {
            grade = 'D';
        } else if(total >= 0 && total <= 49) {
            grade = 'F';
        } else {
            System.out.println("Error wrong number exception or input");
            grade = '!';
        }
        System.out.println("-------------Grade Repost-------------");
        System.out.println("ID : " + id);
        System.out.println("Name: " + firstname + " " + lastname);
        System.out.println("Midterm: " + mid);
        System.out.println("Final: " + fin);
        System.out.println("Homework: " + hw);
        System.out.println("--------------------------------------");
        System.out.println("Total: " + total);
        System.out.println("Grade: " + grade);
        System.out.println("--------------------------------------");
    }
}
