
public final class Subject {

    private String name;
    private int credithours;
    private double grade;

    Subject(String name, int credithours, double grade) {
        this.name = name;
        this.credithours = credithours;
        setGrade(grade);
    }

    //   ===========Getters========== //
    public String getSubjectName() {
        return this.name;
    }

    public int getCerditHours() {
        return this.credithours;
    }

    public double getGrade() {
        return this.grade;
    }

    //   ===========Setters========== //
    public void setSubjectName(String name) {
        this.name = name;
    }

    public void setGrade(double grade) {
        if (isValidGrade(grade)) {
            this.grade = grade;
        } else {
            System.out.println("(Enter Valid Grade)");
        }
    }

    public void setCredithours(int credithours) {
        this.credithours = credithours;
    }

    public boolean isValidGrade(double grade) {
        return grade <= 100 && grade >= 0;
    }

    public String setGradeLetter() {
        // A,A+, A-
        if (grade >= 97) {
            return "A+";
        } else if (grade >= 93 && grade < 97) {
            return "A";
        } else if (grade >= 90 && grade < 93) {
            return "A-";
        } // B+,B,B-
        else if (grade >= 87 && grade < 90) {
            return "B+";
        } else if (grade >= 83 && grade < 87) {
            return "B";
        } else if (grade >= 80 && grade < 83) {
            return "B-";
        } // C+,C,C-
        else if (grade >= 77 && grade < 80) {
            return "C+";
        } else if (grade >= 73 && grade < 77) {
            return "C";
        } else if (grade >= 70 && grade < 73) {
            return "C-";
        } // D+,D,D-
        else if (grade >= 67 && grade < 70) {
            return "D+";
        } else if (grade >= 63 && grade < 67) {
            return "D";
        } else if (grade >= 60 && grade < 63) {
            return "D-";
        } // Fail
        else if (grade < 60) {
            return "F!!";
        } else {
            return "Erorr.....!!!";
        }

    }

    @Override
    public String toString() {
        return "Subject : " + this.name + "  |  Hours : " + this.credithours + "  |   Grade : " + setGradeLetter();
    }

}
