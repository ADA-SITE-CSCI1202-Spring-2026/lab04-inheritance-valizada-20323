class Teacher extends Person {

    private String   department;
    private String[] courses;

    public Teacher() {
        super();
        this.department = "";
        this.courses    = new String[]{};
    }

    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses    = courses;
    }

    public String   getDepartment() { return department; }
    public String[] getCourses()    { return courses;    }

    public void setDepartment(String department)  { this.department = department; }
    public void setCourses   (String[] courses)   { this.courses    = courses;    }

    @Override
    public String toString() {
        String courseList = "[";
        for (int i = 0; i < courses.length; i++) {
            courseList += courses[i];
            if (i < courses.length - 1) courseList += ", ";
        }
        courseList += "]";

        return "Teacher Name=" + getFirstName() +
               ", Last Name="   + getLastName()   +
               ", Gender="     + getGender()     +
               ", Department=" + department      +
               ", Courses="    + courseList     ;
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (this == t) return true;

        if (!super.equals(t)) return false;

        if (!this.department.equalsIgnoreCase(t.department)) return false;

        if (this.courses.length != t.courses.length) return false;
        for (int i = 0; i < this.courses.length; i++) {
            if (!this.courses[i].equalsIgnoreCase(t.courses[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Teacher t1 = new Teacher();
        t1.setFirstName("Azar");
        t1.setLastName("Aliyev");
        t1.setGender("Male");
        t1.setDepartment("IT");
        t1.setCourses(new String[]{"PP2"});

        Teacher t2 = new Teacher("Azar", "Aliyev", "Male",
                                 "IT",
                                 new String[]{"PP2"});

        Teacher t3 = new Teacher("Orkhan", "Mammadov", "Male",
                                 "IT",
                                 new String[]{"Network"});

        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);

        System.out.println("\nt1 equals t2 is " + t1.equals(t2));
        System.out.println("t1 equals t3 is " + t1.equals(t3));

        System.out.println("\nFirst Name : " + t3.getFirstName());
        System.out.println("Department : " + t3.getDepartment());
        System.out.print  ("Courses : ");
        for (String c : t3.getCourses()) System.out.print(c + " ");
        System.out.println();
    }
}
