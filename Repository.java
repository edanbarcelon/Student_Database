import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    private final String url = "jdbc:sqlite:student_list.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC driver not found. Add the JAR to your project.");
            e.printStackTrace();
        }
    }

    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                     "studentID TEXT PRIMARY KEY," +
                     "firstName TEXT NOT NULL," +
                     "middleName TEXT," +
                     "lastName TEXT NOT NULL," +
                     "age INTEGER," +
                     "height REAL," +
                     "weight REAL," +
                     "course TEXT," +
                     "section TEXT," +
                     "emailAdd TEXT)";
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students(studentID, firstName, middleName, lastName, age, height, weight, course, section, emailAdd) " +
                     "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getStudentID());
            pstmt.setString(2, student.getFirstName());
            pstmt.setString(3, student.getMiddleName());
            pstmt.setString(4, student.getLastName());
            pstmt.setInt(5, student.getAge());
            pstmt.setDouble(6, student.getHeight());
            pstmt.setDouble(7, student.getWeight());
            pstmt.setString(8, student.getCourse());
            pstmt.setString(9, student.getSection());
            pstmt.setString(10, student.getEmailAdd());
            pstmt.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student();
                s.setStudentID(rs.getString("studentID"));
                s.setFirstName(rs.getString("firstName"));
                s.setMiddleName(rs.getString("middleName"));
                s.setLastName(rs.getString("lastName"));
                s.setAge(rs.getInt("age"));
                s.setHeight(rs.getDouble("height"));
                s.setWeight(rs.getDouble("weight"));
                s.setCourse(rs.getString("course"));
                s.setSection(rs.getString("section"));
                s.setEmailAdd(rs.getString("emailAdd"));
                list.add(s);
            }
        }
        return list;
    }
}