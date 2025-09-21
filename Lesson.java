// Common interface
interface CourseComponent {
    void showDetails();
}

// Lesson class
class Lesson implements CourseComponent {
    private String title;
    private String duration;
    private String instructorName;

    public Lesson(String title, String duration, String instructorName) {
        this.title = title;
        this.duration = duration;
        this.instructorName = instructorName;
    }

    @Override
    public void showDetails() {
        System.out.println("Lesson: " + title + ", Duration: " + duration + ", Instructor: " + instructorName);
    }
}

// CourseModule class (composite)
import java.util.ArrayList;
import java.util.List;

class CourseModule implements CourseComponent {
    private String moduleName;
    private List<CourseComponent> components = new ArrayList<>();

    public CourseModule(String moduleName) {
        this.moduleName = moduleName;
    }

    public void addComponent(CourseComponent component) {
        components.add(component);
    }

    @Override
    public void showDetails() {
        System.out.println("Module: " + moduleName);
        for (CourseComponent c : components) {
            c.showDetails();
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Lesson l1 = new Lesson("Intro to Java", "2 hours", "Dr. Smith");
        Lesson l2 = new Lesson("OOP Concepts", "3 hours", "Prof. John");

        CourseModule subModule = new CourseModule("Advanced Topics");
        subModule.addComponent(new Lesson("Inheritance", "1.5 hours", "Dr. Alice"));

        CourseModule mainModule = new CourseModule("Java Programming");
        mainModule.addComponent(l1);
        mainModule.addComponent(l2);
        mainModule.addComponent(subModule);

        mainModule.showDetails();
    }
}
