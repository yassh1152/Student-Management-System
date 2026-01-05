package RowMapper;

import StudentManagement.API.Student;
import org.springframework.jdbc.core.RowMapper;

import javax.swing.tree.TreePath;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<Student> {
   // @Override
   public Student mapRow(ResultSet rs, int rowNum) throws SQLException{
       Student student=new Student();
       student.setId(rs.getInt("id"));//1
       student.setName(rs.getString("name"));//2
       student.setMobile(rs.getLong("mobile"));//3
       student.setCountry(rs.getString("country"));//4
      return student;
   }


}
