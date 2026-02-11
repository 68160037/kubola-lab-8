import java.util.Scanner;
// 1. สร้างคลาส Student เพื่อเป็นพิมพ์เขียวของนักเรียน
class Student {
    private int id;
    private String firstname;
    private String lastname;
    private int midterm, fin, hw;
    // Constructor: ใช้สำหรับสร้าง Object และกำหนดค่าเริ่มต้น
    public Student(int id, String firstname, String lastname, int midterm, int fin, int hw) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.midterm = midterm;
        this.fin = fin;
        this.hw = hw;
    }
    // Method สำหรับคำนวณคะแนนรวม
    public int getTotalScore() {
        return midterm + fin + hw;
    }
    // Method สำหรับคำนวณเกรด
    public char getGrade() {
        int total = getTotalScore();
        if (total >= 80) return 'A';
        else if (total >= 70) return 'B';
        else if (total >= 60) return 'C';
        else if (total >= 50) return 'D';
        else return 'F';
    }
    // Method สำหรับแสดงข้อมูลของนักเรียนคนนี้
    public void printReport(int row) {
        System.out.println("Student " + row);
        System.out.println("Student ID : " + id);
        System.out.println("Student Name : " + firstname + " " + lastname);
        System.out.println("Midterm score : " + midterm);
        System.out.println("Final score : " + fin);
        System.out.println("Homework score : " + hw);
        System.out.println("---------------TOTAL-----------------");
        System.out.println("Total score : " + getTotalScore());
        System.out.println("Grade : " + getGrade());
        System.out.println("--------------------------------------");
    }
}
