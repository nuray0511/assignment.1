public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Aruzhan", "240001", "Software Engineering");
        Student s2 = new Student("Dias", "240002", "Big Data Analysis");
        Student s3 = new Student("Madina", "240003", "Cyber Security");
        Student s4 = new Student("Timur", "240004", "Information Systems");
        Student s5 = new Student("Dana", "240005", "Media Technologies");

        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.2);
        s2.addCredits(25);

        s3.updateGPA(3.6);
        s3.addCredits(35);

        s4.updateGPA(2.9);
        s4.addCredits(20);

        s5.updateGPA(3.9);
        s5.addCredits(40);

        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());
        System.out.println(s4.toString());
        System.out.println(s5.toString());

        Course course = new Course("Object-Oriented Programming", "Askar Khaimuldin", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println(course.toString());
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.println("Course average GPA: " + course.courseAverageGPA());

        Student[] allStudents = {s1, s2, s3, s4, s5};
        System.out.println("Top GPA student: " + getTopStudent(allStudents));
        System.out.println("Honors students count: " + countHonors(allStudents));
        System.out.println("Total credits earned: " + totalCredits(allStudents));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum = sum + arr[i].getCredits();
            }
        }
        return sum;
    }
}