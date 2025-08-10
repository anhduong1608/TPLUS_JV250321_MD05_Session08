package ra.edu.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.entity.Student;
import ra.edu.service.StudentService;

import java.util.List;

@Controller
@RequestMapping(value = {"/", "student"})
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public String students(Model model) {
        List<Student> students = studentService.findAll();
        model.addAttribute("students", students);
        return "list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") int id, Model model) {
        System.out.println(id);
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        return "update_home";

//        System.out.println("Student from form: " + student.getName());
//        model.addAttribute("student", student);
//        return "update_home";
    }


    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult, Model model) {
        System.out.println("Student from form: " + student.getName());
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());

        if (bindingResult.hasErrors()) {
            model.addAttribute("student", student);
            return "update_home";
        } else {
            boolean updateResult = studentService.update(student);
            if (updateResult) {
                return "redirect:/";
            } else {
                model.addAttribute("student", student);
                model.addAttribute("msg", "update error");
                return "update_home";
            }
        }

    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());  // Khởi tạo student để bind vào form
        return "add_home";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("student", student);
            return "add_home";
        } else {
            if (studentService.isExistEmail(student.getEmail())) {
                if (studentService.addStudent(student)) {
                    return "redirect:/student";
                } else {
                    model.addAttribute("msg", "add error!please again check ");
                    model.addAttribute("student", student);
                    return "add_home";
                }

            } else {
                bindingResult.rejectValue("email", "error.email", "email not unique");
                model.addAttribute("student", student);
                return "add_home";
            }
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id, Model model) {
        if (studentService.deleteStudent(id)) {
            return "redirect:/";
        } else {
            model.addAttribute("msg", "delete error");
            return "list";
        }
    }
}
