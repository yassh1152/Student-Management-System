package StudentManagement.Service;

import RowMapper.StudentRowMapper;
import StudentManagement.API.Student;
import StudentManagement.DAO.StudentDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{
    @Autowired
    private StudentDAO studentDAO;
    @Override
    public List<Student> loadStudent() {
        List<Student> studentList=studentDAO.loadstudents();
        return studentList;
    }

    @Override
    public void saveStudent(Student student) {
        // WRIRE THE BUSINESS LOGIC

        if(student.getCountry().equals("UK")){
            System.out.println("Successfully Mail Sent to " + student.getName());
        }
        studentDAO.saveStudent(student);

    }

    @Override
    public Student getStudent(int id) {
        return studentDAO.getStudent(id);
    }

    @Override
    public void deleteStudent(int id) {
        studentDAO.deleteStudent(id);

    }


}
