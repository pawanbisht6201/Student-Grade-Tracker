public class Student {

private String studentId;
private String rollNo;
private String name;

private int english;
private int maths;
private int physics;
private int chemistry;
private int computer;
private int hindi;

public Student(String studentId,
               String rollNo,
               String name,
               int english,
               int maths,
               int physics,
               int chemistry,
               int computer,
               int hindi) {

    this.studentId = studentId;
    this.rollNo = rollNo;
    this.name = name;

    this.english = english;
    this.maths = maths;
    this.physics = physics;
    this.chemistry = chemistry;
    this.computer = computer;
    this.hindi = hindi;
}

public String getStudentId() {
    return studentId;
}

public String getRollNo() {
    return rollNo;
}

public String getName() {
    return name;
}

public int getEnglish() {
    return english;
}

public int getMaths() {
    return maths;
}

public int getPhysics() {
    return physics;
}

public int getChemistry() {
    return chemistry;
}

public int getComputer() {
    return computer;
}

public int getHindi() {
    return hindi;
}

public int getTotal() {

    return english +
            maths +
            physics +
            chemistry +
            computer +
            hindi;
}

public double getPercentage() {

    return getTotal() / 6.0;
}

public String getGrade() {

    double p = getPercentage();

    if (p >= 90)
        return "A+";

    if (p >= 80)
        return "A";

    if (p >= 70)
        return "B";

    if (p >= 60)
        return "C";

    if (p >= 40)
        return "D";

    return "Fail";
}

public String getPosition() {

    double p = getPercentage();

    if (p >= 90)
        return "1st Position";

    if (p >= 80)
        return "2nd Position";

    if (p >= 70)
        return "3rd Position";

    return "Needs Improvement";
}

public String getStatus() {

    if (english < 33 ||
        maths < 33 ||
        physics < 33 ||
        chemistry < 33 ||
        computer < 33 ||
        hindi < 33) {

        return "FAIL";
    }

    return "PASS";
}


}
