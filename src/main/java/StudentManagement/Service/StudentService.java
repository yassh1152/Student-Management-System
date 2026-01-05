package StudentManagement.Service;

import StudentManagement.API.Student;

import java.util.List;

public interface StudentService {

    List<Student> loadStudent();

    void saveStudent(Student student);

    Student getStudent(int id);

    void deleteStudent(int id);

}
