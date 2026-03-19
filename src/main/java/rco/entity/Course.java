package rco.entity;

import java.util.Scanner;

public class Course {
    private String courseId;
    private String courseName;
    private int credit;
    private double tuitionFee;
    private String instructor;
    private boolean status;

    // Constructor không tham số
    public Course() {}

    // Constructor đầy đủ
    public Course(String courseId, String courseName, int credit, double tuitionFee, String instructor, boolean status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
        this.tuitionFee = tuitionFee;
        this.instructor = instructor;
        this.status = status;
    }

    // Getter & Setter
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void inputData(Scanner sc){

        // ID: CO + 3 số
        while (true){
            System.out.print("Nhap ma khoa hoc : ");
            String id = sc.nextLine();

            if (id.matches("CO\\d{3}")){
                this.courseId = id.toUpperCase();
                break;
            }
            System.out.println("Ma phai dung dinh dang (VD: CO001)");
        }

        // Name
        while (true){
            System.out.print("Nhap ten khoa hoc: ");
            String name = sc.nextLine();

            if(!name.isEmpty() && name.length() >= 5){
                this.courseName = name;
                break;
            }
            System.out.println("Ten >= 5 ky tu");
        }

        // Credit
        while (true){
            System.out.print("Nhap so tin chi (0 < credit < 10): ");
            int credit = Integer.parseInt(sc.nextLine());

            if(credit > 0 && credit < 10){
                this.credit = credit;
                break;
            }
            System.out.println("So tin chi khong hop le");
        }

        // Tuition
        while (true){
            System.out.print("Nhap hoc phi: ");
            double fee = Double.parseDouble(sc.nextLine());

            if(fee > 0){
                this.tuitionFee = fee;
                break;
            }
            System.out.println("Hoc phi phai > 0");
        }

        // Instructor
        while (true){
            System.out.print("Nhap giang vien: ");
            String ins = sc.nextLine();

            if(!ins.isEmpty()){
                this.instructor = ins;
                break;
            }
            System.out.println("Khong duoc de trong");
        }

        // Status mặc định
        this.status = true;
    }

    public void displayData(){
        System.out.printf("| %-6s | %-20s | %-3d | %-10.1f | %-15s | %-8s |\n",
                courseId,
                courseName,
                credit,
                tuitionFee,
                instructor,
                status ? "Dang mo" : "Da dong"
        );
    }
}