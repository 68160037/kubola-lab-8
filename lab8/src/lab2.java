import java.util.Scanner;
public class lab2 {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int[] id = new int[2];
        String[]firstname = new String[2];
        String[]lastname = new String[2];
        int[]midterm = new int[2];
        int[]fin = new int[2];
        int[]hw = new int[2];
        int[]total = new int[2];
        String[]grade = new String[2];

        for(int i=0;i<2;i++) {
            System.out.println("Student"+(i+1)+"g");
            System.out.print("Enter ID : ");
            id[i]= input.nextInt();
            input.nextLine();
            System.out.print("Enter Firstname : ");
            firstname[i]= input.nextLine();
            System.out.print("Enter Lastname : ");
            lastname[i]= input.nextLine();

            System.out.print("Enter Midterm score : ");
            midterm[i]= input.nextInt();
            System.out.print("Enter Final score : ");
            fin[i]= input.nextInt();
            System.out.print("Enter Homework score : ");
            hw[i]= input.nextInt();
            System.out.println("------------------------------------------");

            total[i] = midterm[i]+fin[i]+hw[i];
            if(total[i] >= 80 ) grade[i] = "A";
            else if (total[i] >= 70 ) grade[i] = "B";
            else if(total[i] >= 60 ) grade[i] = "C";
            else if(total[i] >= 50 ) grade[i] = "D";
            else grade[i] = "F";
        }

        System.out.println("---------------grade Report--------------");
        for(int i=0;i<2;i++) {
            System.out.println("Student"+ (i+1)+"g");
            System.out.println("Student ID : "+ id[i]);
            System.out.println("Student Name : "+ firstname[i]+" "+lastname[i]);
            System.out.println("Midterm score : "+ midterm[i]);
            System.out.println("Final score : "+ fin[i]);
            System.out.println("Homework score : "+ hw[i]);
            System.out.println("-----------------------------------------");
            System.out.println("Total score : "+ total[i]);
            System.out.println("Grade : "+ grade[i]);
            System.out.println("-----------------------------------------");
        }
    }
}
