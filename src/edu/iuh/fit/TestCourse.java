/**
 * @description: Test class with menu to manage CourseList functions and print results in table format
 * @author: Truong Huu Tri
 * @version: 1.0
 * @created: 05-Sep-2025 10:30:00 PM
 */
package edu.iuh.fit;

import java.util.*;

public class TestCourse {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList list = new CourseList();
        int choice;

        do {
            System.out.println("\n--- Course Management Menu ---");
            System.out.println("1. Add course");
            System.out.println("2. Remove course");
            System.out.println("3. Find by ID");
            System.out.println("4. Find by Title");
            System.out.println("5. Find by Department");
            System.out.println("6. Sort by Title");
            System.out.println("7. Find courses with max credit");
            System.out.println("8. Find department with most courses");
            System.out.println("9. Display all courses");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter id: ");
                        String id = sc.nextLine();
                        System.out.print("Enter title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter credit: ");
                        int credit = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter department: ");
                        String dept = sc.nextLine();
                        list.addCourse(new Course(id, title, credit, dept));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter id to remove: ");
                    String rid = sc.nextLine();
                    if (!list.removeCourse(rid)) {
                        System.out.println("Course not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    String fid = sc.nextLine();
                    Course c = list.findById(fid);
                    System.out.println(c == null ? "Not found" : c);
                    break;
                case 4:
                    System.out.print("Enter title keyword: ");
                    String ftitle = sc.nextLine();
                    List<Course> foundT = list.findByTitle(ftitle);
                    if (foundT == null) System.out.println("Not found");
                    else foundT.forEach(System.out::println);
                    break;
                case 5:
                    System.out.print("Enter department: ");
                    String fdept = sc.nextLine();
                    List<Course> foundD = list.findByDepartment(fdept);
                    if (foundD == null) System.out.println("Not found");
                    else foundD.forEach(System.out::println);
                    break;
                case 6:
                    list.sortByTitle().forEach(System.out::println);
                    break;
                case 7:
                    list.findMaxCreditCourses().forEach(System.out::println);
                    break;
                case 8:
                    String dept = list.findDeptWithMostCourses();
                    System.out.println(dept == null ? "No courses available" : "Department with most courses: " + dept);
                    break;
                case 9:
                    list.display();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}
