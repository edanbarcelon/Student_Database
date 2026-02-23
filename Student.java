public class Student {
    private String studentID;
    private String firstName;
    private String middleName;
    private String lastName;
    private int age;
    private double height;
    private double weight;
    private String course;
    private String section;
    private String emailAdd;

    public Student() {}

    public Student(String firstName, String middleName, String lastName,
                   int age, double height, double weight,
                   String course, String section, String emailAdd) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.course = course;
        this.section = section;
        this.emailAdd = emailAdd;
    }

    public Student(String studentID, String firstName, String middleName, String lastName,
                   int age, double height, double weight,
                   String course, String section, String emailAdd) {
        this.studentID = studentID;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.course = course;
        this.section = section;
        this.emailAdd = emailAdd;
    }

    public String getStudentID() { return studentID; }
    public void setStudentID(String studentID) { this.studentID = studentID; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public String getEmailAdd() { return emailAdd; }
    public void setEmailAdd(String emailAdd) { this.emailAdd = emailAdd; }
}