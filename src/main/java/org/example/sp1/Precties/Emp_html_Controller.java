
package org.example.sp1.Precties;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employee")
public class Emp_html_Controller{

    private final Emp_Servics empServics;

    public Emp_html_Controller(Emp_Servics empServics) {
        this.empServics = empServics;
    }

    @GetMapping
    public String home() {
        return "employee";
    }

    @PostMapping("/employe")
    public String employ(
            @RequestParam String description,
            Model model) {

        if (description == null || description.isBlank()) {
            model.addAttribute("error", "Please enter employee description");
            return "employee";
        }

        Emp_Entity result = empServics.employee(description);

        model.addAttribute("employee", result);

        return "employee";
    }
}
