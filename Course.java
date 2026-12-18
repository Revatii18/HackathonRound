package hacakthontka.dec17.com;

public class Course {
    int courseId;
    String courseName;
    int duration;
    double fees;

    public Course(int courseId, String courseName, int duration, double fees) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
        this.fees = fees;
    }

    @Override
    public String toString() {
        return courseId + " | " + courseName + " | " + duration + " months | ₹" + fees;
    }
}

