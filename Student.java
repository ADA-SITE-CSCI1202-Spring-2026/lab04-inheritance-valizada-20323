class Student extends Person {

    private String studentId;

    public Student() {
        super();
        this.studentId = "";
    }

    public Student(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }

    public void setStudentId(String studentId) { this.studentId = studentId; }

    @Override
    public String toString() {
        return "Student Name=" + getFirstName() +
               ", Last Name="  + getLastName()  +
               ", Gender="    + getGender()    +
               ", studentId=" + studentId   ;
    }

    public boolean equals(Student s) {
        if (s == null) return false;
        if (this == s) return true;
        if (!super.equals(s)) return false;
        return this.studentId.equalsIgnoreCase(s.studentId);
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setFirstName("Ali");
        s1.setLastName("Aliyev");
        s1.setGender("Male");
        s1.setStudentId("S001");

        Student s2 = new Student("Ali", "Aliyev", "Male", "S001");
        Student s3 = new Student("Farid", "Mammadov", "Male", "S002");

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        System.out.println("\ns1 equals s2 is " + s1.equals(s2));
        System.out.println("s1 equals s3  is " + s1.equals(s3));

        System.out.println("\nFirst Name : " + s3.getFirstName());
        System.out.println("Last Name  : " + s3.getLastName());
        System.out.println("Student ID : " + s3.getStudentId());
    }
}
