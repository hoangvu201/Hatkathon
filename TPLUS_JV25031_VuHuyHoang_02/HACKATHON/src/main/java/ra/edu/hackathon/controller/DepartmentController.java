package ra.edu.hackathon.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.edu.hackathon.model.Department;
import ra.edu.hackathon.service.DepartmentService;

import java.util.List;

@Controller
@RequestMapping(value = {"/","/department"})
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public String departmentList(@RequestParam( value = "name",required = false) String name, Model model){
        List<Department> departments;
        if (name != null && !name.isEmpty()){
            departments = departmentService.findByDepartmentName(name);
        }else {
            departments = departmentService.findAll();
        }
        model.addAttribute("departments",departments);
        return "department/departmentList";
    }

    @GetMapping("/add")
    public String formAdd(Model model){
        model.addAttribute("department",new Department());
        return "department/addDepartment";
    }

    @PostMapping("/add")
    public String addDepartment(@Valid @ModelAttribute("department")Department department, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()){
            return "department/addDepartment";
        }
        if (departmentService.checkDepartmentName(department.getDepartmentName())){
            model.addAttribute("error","Tên phòng ban đã tồn tại");
            return "department/addDepartment";
        }
        if (departmentService.save(department)){
            model.addAttribute("department",department);
            return "redirect:/department";
        }else {
            return "department/addDepartment";
        }
    }

    @GetMapping("/update/{id}")
    public String formUpdate(@PathVariable int id, Model model){
        Department department = departmentService.findById(id);
        model.addAttribute("department",department);
        return "department/updateDepartment";
    }

    @PostMapping("/update/{id}")
    public String updateDepartment(@Valid @ModelAttribute("department")Department department, BindingResult bindingResult, Model model, @PathVariable String id){
        if (bindingResult.hasErrors()){
            return "department/updateDepartment";
        }
        if (departmentService.checkDepartmentName(department.getDepartmentName())) {
            model.addAttribute("error","Tên phòng ban đã tồn tại");
            return "department/updateDepartment";
        }
        departmentService.update(department);
        return "redirect:/department";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id, Model model){
        Department department = departmentService.findById(id);
        departmentService.delete(department);
        model.addAttribute("department",department);
        return "department/deleteDepartment";
    }
}
