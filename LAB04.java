class Person {
    private String firstName;
    private String lastName;
    private String gender;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String toString() {
        return "First: " + firstName + ", Last: " + lastName + ", gender: " + gender;
    }

    public boolean equals(Person p) {
        if (p == null) return false;
        return this.firstName.equals(p.firstName) &&
                this.lastName.equals(p.lastName) &&
                this.gender.equals(p.gender);
    }
}

class Teacher extends Person {
    private String department;

    private String courses;

    public Teacher(String firstName, String lastName, String gender, String department, String courses) {
        super(firstName, lastName, gender);
        this.department = department;

        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getCourses() {
        return courses;
    }
    public void setCourses(String courses) {
        this.courses = courses;

    }

    public String toString() {
        return super.toString() + ", DEPT: " + department + ", Courses: " + courses;
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        return super.equals(t) &&
                this.department.equals(t.department) &&
                this.courses.equals(t.courses);
    }
}

class Student extends Person {
    private String studentId;

    public Student(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String toString() {
        return super.toString() + ", ID: " + studentId;
    }

    public boolean equals(Student s) {
        if (s == null) return false;
        return super.equals(s) && this.studentId.equals(s.studentId);
    }
}

class PhdStudent extends Student {
    private String department;
    private String courses;

    public PhdStudent(String firstName, String lastName, String gender, String studentId, String department, String courses) {
        super(firstName, lastName, gender, studentId);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getCourses() {
        return courses; }
    public void setCourses(String courses) { this.courses = courses; }

    public String toString() {
        return super.toString() + ", PHD Dept: " + department + ", PHD Courses: " + courses;
    }

    public boolean equals(PhdStudent pStud) {
        if (pStud == null) return false;
        return super.equals(pStud) &&
                this.department.equals(pStud.department) &&
                this.courses.equals(pStud.courses);
    }
}

public class Main {
    public static void main(String[] args) {
        Teacher t = new Teacher("fName1", "lname1", "g1", "dept1", "c1");
        Student s = new Student("firstName2", "lName2", "g2", "id1");
        PhdStudent p = new PhdStudent("fName3", "lName3", "g3", "id2", "dept2", "c2");

        System.out.println(t.toString());


        System.out.println(s.toString());
        System.out.println(p.toString());

        PhdStudent pCopy = new PhdStudent("fName3", "lName3", "g3", "id2", "dept2", "c2");
        System.out.println("Match: " + p.equals(pCopy));
    }
}