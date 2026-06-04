
import java.util.ArrayList;

public class Student {

    private String name;
    private int id;
    private String major;
    @SuppressWarnings("FieldMayBeFinal")
    private ArrayList<Subject> Subjects;

    Student(int id, String name, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.Subjects = new ArrayList<>();
    }

    //   ===========Getters========== //
    public String getStudentName() {
        return this.name;
    }

    public int getStudentId() {
        return this.id;
    }

    public String getStudentMajor() {
        return this.major;
    }

    //   ===========Setters========== //
    public void setStudentId(int id) {
        this.id = id;
    }

    public void setStudentName(String name) {
        this.name = name;
    }

    public void setStudentMajor(String major) {
        this.major = major;
    }

    public void Addsubject(Subject Subject) {
        this.Subjects.add(Subject);
    }

    public void DisplayStudentInfo() {
        System.out.println("My id is : " + this.id);
        System.out.println("My name is : " + this.name);
        System.out.println("My major is : " + this.major);
        System.out.println("======= Subjects =======");
        for (Subject subject : Subjects) {
            System.out.println(subject);
        }
    }

    public double calcuateGPA() {
        double TotalPoints = 0;
        int TotalHours = 0;
        for (Subject subject : Subjects) {
            TotalPoints += subject.getCerditHours() * subject.getGrade();
            TotalHours += subject.getCerditHours();
        }
        return TotalPoints / TotalHours;
    }

    public boolean removeSubjectFromStudent(String name) {
        for (int i = 0; i < Subjects.size(); i++) {
            if (Subjects.get(i).getSubjectName().equalsIgnoreCase(name)) {
                Subjects.remove(i);
                return true;
            }
        }
        return false;
    }


    public String getStudentInfo() {
    StringBuilder info = new StringBuilder();

    info.append("ID : ").append(id).append("\n");
    info.append("Name : ").append(name).append("\n");
    info.append("Major : ").append(major).append("\n\n");

    info.append("Subjects:\n");

    for (Subject s : Subjects) {
        info.append(s.toString()).append("\n");
    }

    return info.toString();
}
}
