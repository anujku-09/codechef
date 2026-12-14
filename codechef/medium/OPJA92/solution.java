// Base class
class Student {
    private String studentName;

    public Student(String studentName) {
        this.studentName = studentName;
    }

    public void displayDetails() {
        System.out.println(studentName);
    }
}

// Graduate class (inherits from Student)
class Graduate extends Student {
    private int graduationYear;

    public Graduate(String studentName, int graduationYear) {
        super(studentName);
        this.graduationYear = graduationYear;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println(graduationYear);
    }
}

// Postgraduate class (inherits from Graduate)
class Postgraduate extends Graduate {
    private String thesisTopic;

    public Postgraduate(String studentName, int graduationYear, String thesisTopic) {
        super(studentName, graduationYear);
        this.thesisTopic = thesisTopic;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println(thesisTopic);
    }
}

class Codechef {
    public static void main(String[] args) {
        // Create instances of Student and Postgraduate
        Student student = new Student("Alice");
        Postgraduate postgraduate = new Postgraduate("Carol", 2025, "Quantum Mechanics");

        // Display details of each student type
        student.displayDetails();
        System.out.println();
        postgraduate.displayDetails();
    }
}