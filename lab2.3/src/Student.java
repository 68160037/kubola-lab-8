class Student {
    // Attributes (Field)
    int id;
    String firstName;
    String lastName;
    int midterm;
    int fin;
    int hw;
    // Constructor: สำหรับสร้าง Object นักเรียนพร้อมกำหนดค่าเริ่มต้น
    public Student(int id, String firstName, String lastName, int midterm, int fin, int hw) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.midterm = midterm;
        this.fin = fin;
        this.hw = hw;
    }
    // Method: สำหรับคำนวณคะแนนรวม
    public int getTotalScore() {
        return midterm + fin + hw;
    }
    // Method: สำหรับคำนวณเกรด
    public String getGrade() {
        int total = getTotalScore();
        if (total >= 80) return "A";
        if (total >= 70) return "B";
        if (total >= 60) return "C";
        if (total >= 50) return "D";
        return "F";
    }
    // Method: สำหรับแสดงข้อมูลส่วนตัว
    public void displayInfo(int index) {
        System.out.println("Student " + (index + 1));
        System.out.println("Student ID : " + id);
        System.out.println("Student Name : " + firstName + " " + lastName);
        System.out.println("Midterm score : " + midterm);
        System.out.println("Final score : " + fin);
        System.out.println("Homework score : " + hw);
        System.out.println("-----------------------------------------");
        System.out.println("Total score : " + getTotalScore());
        System.out.println("Grade : " + getGrade());
        System.out.println("-----------------------------------------");
    }
}
