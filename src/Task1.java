

class Student{
    private int studentId;
    private String studentName;
    private String course;
    private double percentage;

    public Student(int studentId, String studentName, String course, double percentage) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.percentage = percentage;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
    public void displayStudentDetails(){
        System.out.println("Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", course='" + course + '\'' +
                ", percentage=" + percentage +
                '}');
    }
}

public class Task1 {
    public static void main(String[] args) {
        Student student1=new Student(1,"Sanket","Java Developer Course",92.4);
        Student student2 = new Student(2, "Rahul", "python Course", 88.7);
        Student student3 = new Student(3, "Priya", "Mern Development Course", 95.2);

        student1.displayStudentDetails();
        student2.displayStudentDetails();
        student3.displayStudentDetails();
    }
}
