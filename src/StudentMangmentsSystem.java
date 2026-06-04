
import java.util.ArrayList;

public class StudentMangmentsSystem {

    public ArrayList<Student> Students;

    StudentMangmentsSystem() {
        this.Students = new ArrayList<>();
    }

    public void addNewStudent(Student s) {
        this.Students.add(s);
    }

    public void addSubjectToStudents(int id, Subject subject) {
        Student s = this.searchAboStudent(id);
        if (s != null) {
            s.Addsubject(subject);
        }
    }

    public Student searchAboStudent(int id) {
        for (Student student : Students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }
        return null;
    }

    public void DisplayStudentInfo(int id) {
        Student s = this.searchAboStudent(id);
        if (s != null) {
            s.DisplayStudentInfo();
        }
    }

    public void DisplayGpa(int id) {
        Student s = this.searchAboStudent(id);
        if (s != null) {
            s.DisplayStudentInfo();
            s.calcuateGPA();
        }
    }

    public void DisplayAllStudentsInfo() {
        if (Students.isEmpty()) {
            System.out.println(".(No Students Found, Please Check Your Data.!!)");
            return;
        }
        for (Student student : Students) {
            student.DisplayStudentInfo();
        }
    }

    public void removeStudent(int id) {
        Student s = searchAboStudent(id);
        if (s != null) {
            Students.remove(s);
            System.out.println("(Student Removed Sucessfully...)");
        } else {
            System.out.println("(Student Not Found!...)");
        }
    }

    public void removeSubjectFromStudent(int id, String name) {
        Student s = searchAboStudent(id);
        if (s != null) {
            boolean result = s.removeSubjectFromStudent(name);
            if (result) {
                System.out.println("(Subjcet Removed Sucessfully...)");
            } else {
                System.out.println("(Subjcet Not Found!...)");
            }
        } else {

            System.out.println("(Student Not Found!...)");
        }
    }

    public Student getTopStudent() {
        Student Max = Students.get(0);
        for (Student student : Students) {
            if (student.calcuateGPA() > Max.calcuateGPA()) {
                Max = student;
            }
        }
        return Max;
    }

}
