import java.util.Scanner;
public class lab3 {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int[] id = new int[10];
        String[]firstname = new String[10];
        String[]lastname = new String[10];
        int[]midterm = new int[10];
        int[]fin = new int[10];
        int[]hw = new int[10];
        int[]total = new int[10];
        char[]grade = new char[10];

        System.out.println("This program to compute grade");

        for(int i=0;i<10;i++) {
            System.out.println("Student"+(i+1));
            System.out.print("Enter ID : ");
            id[i]= input.nextInt();
            input.nextLine();
            System.out.print("Enter Firstname : ");
            firstname[i]= input.nextLine();
            System.out.print("Enter Lastname : ");
            lastname[i]= input.nextLine();

            System.out.print("Enter Midterm score [30] : ");
            midterm[i]= input.nextInt();
            System.out.print("Enter Final score [30] : ");
            fin[i]= input.nextInt();
            System.out.print("Enter Homework score [40]: ");
            hw[i]= input.nextInt();

            total[i] = midterm[i]+fin[i]+hw[i];
            if(total[i] >= 80 ) grade[i] = 'A';
            else if (total[i] >= 70 ) grade[i] = 'B';
            else if(total[i] >= 60 ) grade[i] = 'C';
            else if(total[i] >= 50 ) grade[i] = 'D';
            else grade[i] = 'F';
        }

        for(int i=0;i<10;i++) {
            System.out.println("Student"+ (i+1));
            System.out.println("Student ID : "+ id[i]);
            System.out.println("Student Name : "+ firstname[i]+" "+lastname[i]);
            System.out.println("Midterm score : "+ midterm[i]);
            System.out.println("Final score : "+ fin[i]);
            System.out.println("Homework score : "+ hw[i]);
            System.out.println("---------------TOTAL-----------------");
            System.out.println("Total score : "+ total[i]);
            System.out.println("--------------------------------------");
            System.out.println("Grade : "+ grade[i]);
            System.out.println("--------------------------------------");
        }
    }
}
