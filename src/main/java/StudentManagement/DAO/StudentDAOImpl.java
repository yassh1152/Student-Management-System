package StudentManagement.DAO;

import RowMapper.StudentRowMapper;
import StudentManagement.API.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class StudentDAOImpl implements  StudentDAO {
    @Autowired
    JdbcTemplate jdbcTemplate;
    @Override
    public List<Student> loadstudents() {
        List<Student> studentList=new ArrayList<>();
        String sql="Select * from Students";
        List<Student> query=jdbcTemplate.query(sql, new StudentRowMapper());
        return query;
    }

    @Override
    public void saveStudent(Student student) {
        // SQL query to insert student data
        String sql = "INSERT INTO students (name, mobile, country) VALUES (?, ?, ?)";

        // Parameters for the query
        Object[] sqlParams = {
                student.getName(),
                student.getMobile(),
                student.getCountry()
        };

        // Execute the update using jdbcTemplate
        jdbcTemplate.update(sql, sqlParams);
    }

    @Override
    public Student getStudent(int id) {

        String sql="Select * From Students where id= ?";
        Student student=jdbcTemplate.queryForObject(sql, new StudentRowMapper(),id);
        return student;
    }

    @Override
    public void deleteStudent(int id) {
        String sql="DELETE FROM STUDENTS WHERE ID = ?";
        jdbcTemplate.update(sql, id);
    }


}
