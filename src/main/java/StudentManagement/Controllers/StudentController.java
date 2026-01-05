package StudentManagement.Controllers;

import StudentManagement.API.Student;
import StudentManagement.DAO.StudentDAO;

import StudentManagement.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {
    @Autowired
    private StudentDAO studentDAO;

    @Autowired
     private StudentService studentService;

    @GetMapping(value = "/showStudent")
    public String showStudentList(Model model){
        // Called SERVICE Method to get Data
        List<Student> studentList=studentService.loadStudent();
        model.addAttribute("students", studentList);
        return "student-list";
    }

    @GetMapping(value = "/showAddStudent")
    public String addStudent(Model model){
        // Called DAO Method to Add Data
        Student studentDTO=new Student();
        model.addAttribute("student", studentDTO);
        return "add-student";
    }

    @PostMapping(value = "/save-student")
    public String saveStudent(Student student){
        // Write a logic to Save Data into DataBase
        System.out.println(student);
        studentService.saveStudent(student);
        return "redirect:/showStudent";
    }

    @GetMapping(value = "/updateStudent")
    public String updateStudent(@RequestParam("userID") int  id, Model model) {

        System.out.println("Looking for Student having id: " + id);

        Student thestudent=studentService.getStudent(id);

        System.out.println(thestudent);

        model.addAttribute("student",thestudent);
        return "add-student";
    }

    @GetMapping(value = "/deleteStudent")
    public String deleteStudent(@RequestParam("userID") int  id) {
        // Capture the id of Student whom you are trying to delete
        //Once Capture the id, do a service call to delete the Student

        studentService.deleteStudent(id);


        return "redirect:/showStudent";
    }



}
