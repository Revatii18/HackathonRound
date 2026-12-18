package hacakthontka.dec17.com;
import java.util.ArrayList;
import java.util.List;

public class CourseManager {
    List<Course> courses = new ArrayList<>();

    // Add course
    public void addCourse(Course c) {
        courses.add(c);
    }

    // Update course
    public void updateCourse(int id, String newName, int newDuration, double newFees) {
        for (Course c : courses) {
            if (c.courseId == id) {
                c.courseName = newName;
                c.duration = newDuration;
                c.fees = newFees;
                System.out.println("Updated: " + c);
                return;
            }
        }
    }

    // Remove course
    public void removeCourse(int id) {
        courses.removeIf(c -> c.courseId == id);
        System.out.println("Removed ID: " + id);
    }

    // Search by name
    public void searchByName(String name) {
        System.out.println("\nSearch Name (" + name + "):");
        for (Course c : courses) {
            if (c.courseName.toLowerCase().contains(name.toLowerCase())) {
                System.out.println(c);
            }
        }
    }

    // Display by duration
    public void displayByDuration(int months) {
        System.out.println("\nDuration (" + months + " months):");
        for (Course c : courses) {
            if (c.duration == months) {
                System.out.println(c);
            }
        }
    }

    // Display by fee range
    public void displayByFeeRange(double min, double max) {
        System.out.println("\nFees between ₹" + min + " and ₹" + max + ":");
        for (Course c : courses) {
            if (c.fees >= min && c.fees <= max) {
                System.out.println(c);
            }
        }
    }

    // Main method to run the program
    public static void main(String[] args) {
        CourseManager manager = new CourseManager();

        // Add dummy records
        manager.addCourse(new Course(101, "Core Java", 2, 15000));
        manager.addCourse(new Course(102, "Java Full Stack", 6, 45000));
        manager.addCourse(new Course(103, "Python Basics", 2, 12000));
        manager.addCourse(new Course(104, "Spring Boot", 4, 30000));

        // Demonstrate operations
        manager.updateCourse(101, "Advanced Java", 3, 20000);
        manager.removeCourse(103);

        manager.searchByName("Java");
        manager.displayByDuration(4);
        manager.displayByFeeRange(18000, 35000);
    }
}
