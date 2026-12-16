public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            this.students = new Student[0];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Student[] getStudents() {
        return students;
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum = sum + students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student top = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (top == null || students[i].getCredits() > top.getCredits()) {
                    top = students[i];
                }
            }
        }
        return top;
    }

    public String toString() {
        return "Course{courseName='" + courseName + "', instructor='" + instructor + "', capacity=" + students.length + "}";
    }
}
