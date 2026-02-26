public class Person {

    private String firstName;
    private String lastName;
    private String gender;

    public Person() {
        this.firstName = "";
        this.lastName  = "";
        this.gender    = "";
    }

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.gender    = gender;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public String getGender()    { return gender;    }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName (String lastName)  { this.lastName  = lastName;  }
    public void setGender   (String gender)    { this.gender    = gender;    }

    @Override
    public String toString() {
        return "Person [firstName=" + firstName +
               ", lastName="  + lastName  +
               ", gender="    + gender    + "]";
    }

    public boolean equals(Person p) {
        if (p == null) return false;
        if (this == p) return true;
        return this.firstName.equalsIgnoreCase(p.firstName) &&
               this.lastName .equalsIgnoreCase(p.lastName)  &&
               this.gender   .equalsIgnoreCase(p.gender);
    }

    public static void main(String[] args) {

        Person p1 = new Person();
        p1.setFirstName("Ali");
        p1.setLastName("Aliyev");
        p1.setGender("Male");

        Person p2 = new Person("Ali", "Aliyev", "Male");
        Person p3 = new Person("Farid",   "Mammadov", "Male");


        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("\np1 equals p2  is " + p1.equals(p2));
        System.out.println("p1 equals p3 is " + p1.equals(p3));
    }
}

