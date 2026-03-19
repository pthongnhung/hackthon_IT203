package rco.business;

import rco.entity.Course;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CourseBusiness {
    List<Course> courseList = new ArrayList<>();

    // 1. Hiển thị danh sách
    public void displayAll(){
        if(courseList.isEmpty()){
            System.out.println("Danh sach rong");
            return;
        }

        System.out.println("--------------------------------------------------------------------------------------");
        System.out.printf("| %-6s | %-20s | %-3s | %-10s | %-15s | %-8s |\n",
                "ID","Name","Cre","Fee","Instructor","Status");
        System.out.println("--------------------------------------------------------------------------------------");

        courseList.forEach(c -> c.displayData());
    }

    // 2. Thêm mới
    public void addCourse(Scanner scanner){
        Course course = new Course();
        course.inputData(scanner);

        boolean exists = courseList.stream()
                .anyMatch(c -> c.getCourseId().equals(course.getCourseId()));

        if (exists){
            System.out.println("Ma khoa hoc da bi trung");
            return;
        }

        courseList.add(course);
        System.out.println("Them thanh cong!");
    }

    // 3. Tìm theo ID
    public Optional<Course> findById(String id){
        return courseList.stream()
                .filter(c -> c.getCourseId().equals(id))
                .findFirst();
    }

    // 4. Cập nhật
    public void updateCourse(String id, Scanner scanner){
        Optional<Course> opt = findById(id);

        if (!opt.isPresent()){
            System.out.println("Khong tim thay khoa hoc");
            return;
        }

        Course course = opt.get();

        System.out.println("1. Ten");
        System.out.println("2. Tin chi");
        System.out.println("3. Hoc phi");
        System.out.println("4. Giang vien");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice){
            case 1:
                System.out.print("Ten moi: ");
                course.setCourseName(scanner.nextLine());
                break;

            case 2:
                while (true){
                    System.out.print("Tin chi moi: ");
                    int credit = Integer.parseInt(scanner.nextLine());
                    if(credit > 0 && credit < 10){
                        course.setCredit(credit);
                        break;
                    }
                    System.out.println("Khong hop le");
                }
                break;

            case 3:
                while (true){
                    System.out.print("Hoc phi moi: ");
                    double fee = Double.parseDouble(scanner.nextLine());
                    if(fee > 0){
                        course.setTuitionFee(fee);
                        break;
                    }
                    System.out.println("Phai > 0");
                }
                break;

            case 4:
                System.out.print("Giang vien moi: ");
                course.setInstructor(scanner.nextLine());
                break;
        }
    }

    // 5. Xóa
    public void deleteCourse(String id){
        int sizeBefore = courseList.size();

        courseList = courseList.stream()
                .filter(c -> !c.getCourseId().equals(id))
                .collect(Collectors.toList());

        if(courseList.size() == sizeBefore){
            System.out.println("Khong tim thay khoa hoc");
        } else {
            System.out.println("Xoa thanh cong");
        }
    }

    // 6. Tìm theo giảng viên
    public void searchByInstructor(String keyword){
        List<Course> result = courseList.stream()
                .filter(c -> c.getInstructor().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());

        if(result.isEmpty()){
            System.out.println("Khong tim thay");
            return;
        }

        result.forEach(c -> c.displayData());
        System.out.println("Tong: " + result.size());
    }

    // 7. Sắp xếp theo học phí giảm dần
    public void sortByFeeDesc(){
        courseList.stream()
                .sorted((c1, c2) -> Double.compare(c2.getTuitionFee(), c1.getTuitionFee()))
                .forEach(c -> c.displayData());
    }

    // 8. Lọc khóa học đang mở
    public void filterActiveCourses(){
        courseList.stream()
                .filter(c -> c.isStatus())
                .forEach(c -> c.displayData());
    }
}