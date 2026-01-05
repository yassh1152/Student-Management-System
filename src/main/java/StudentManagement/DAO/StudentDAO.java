package StudentManagement.DAO;

import StudentManagement.API.Student;

import java.util.List;

public interface StudentDAO {

    List<Student> loadstudents();

    public void saveStudent(Student student);

    Student getStudent(int id);

    void deleteStudent(int id);
}
