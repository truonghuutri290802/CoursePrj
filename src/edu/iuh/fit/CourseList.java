/**
 * @description: Class that manages a list of courses with CRUD, search, and sort operations
 * @author: Truong Huu Tri
 * @version: 1.0
 * @created: 05-Sep-2025 9:05:00 PM
 */

package edu.iuh.fit;
import java.util.*;

public class CourseList {
	private List<Course> courses;

    public CourseList() {
        courses = new ArrayList<>();
    }

    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getId().equals(course.getId())) {
                System.out.println("Error: Course ID already exists.");
                return false;
            }
        }
        return courses.add(course);
    }

    public boolean removeCourse(String id) {
        return courses.removeIf(c -> c.getId().equals(id));
    }

    public Course findById(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    public List<Course> findByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public List<Course> findByDepartment(String dept) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getDepartment().equalsIgnoreCase(dept)) {
                result.add(c);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public List<Course> sortByTitle() {
        List<Course> sorted = new ArrayList<>(courses);
        sorted.sort(Comparator.comparing(Course::getTitle));
        return sorted;
    }

    public List<Course> findMaxCreditCourses() {
        int max = courses.stream().mapToInt(Course::getCredit).max().orElse(0);
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCredit() == max) {
                result.add(c);
            }
        }
        return result;
    }

    public String findDeptWithMostCourses() {
        Map<String, Integer> map = new HashMap<>();
        for (Course c : courses) {
            map.put(c.getDepartment(), map.getOrDefault(c.getDepartment(), 0) + 1);
        }
        return map.isEmpty() ? null : Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public void display() {
        System.out.printf("%-10s %-20s %-5s %-15s\n", "ID", "Title", "Cr", "Department");
        for (Course c : courses) {
            System.out.println(c);
        }
    }
}
