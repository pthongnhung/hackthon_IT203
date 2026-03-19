package rco.presentation;

import rco.business.CourseBusiness;

import java.util.Scanner;

public class CourseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseBusiness business = new CourseBusiness();

        while (true) {
            try {
                System.out.println("***************QUAN LY KHOA HOC***************");
                System.out.println("1. Hien thi danh sach");
                System.out.println("2. Them moi khoa hoc");
                System.out.println("3. Cap nhat theo ma");
                System.out.println("4. Xoa theo ma");
                System.out.println("5. Tim theo giang vien");
                System.out.println("6. Loc khoa hoc dang mo");
                System.out.println("7. Sap xep theo hoc phi giam dan");
                System.out.println("8. Thoat");

                System.out.print("Lua chon: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        business.displayAll();
                        break;

                    case 2:
                        while (true){
                            business.addCourse(sc);

                            System.out.print("Ban co muon them tiep (Y/N)? ");
                            String ans = sc.nextLine();

                            if (!ans.equalsIgnoreCase("Y")){
                                break;
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Nhap ma can sua: ");
                        String idUpdate = sc.nextLine();
                        business.updateCourse(idUpdate, sc);
                        break;

                    case 4:
                        System.out.print("Nhap ma can xoa: ");
                        String idDelete = sc.nextLine();
                        business.deleteCourse(idDelete);
                        break;

                    case 5:
                        System.out.print("Nhap ten giang vien: ");
                        String keyword = sc.nextLine();
                        business.searchByInstructor(keyword);
                        break;

                    case 6:
                        business.filterActiveCourses();
                        break;

                    case 7:
                        business.sortByFeeDesc();
                        break;

                    case 8:
                        System.out.println("Thoat chuong trinh!");
                        return;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (Exception e) {
                System.out.println("Loi nhap du lieu! Vui long nhap lai.");
            }
        }
    }
}