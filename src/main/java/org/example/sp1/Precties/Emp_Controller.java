package org.example.sp1.Precties;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class Emp_Controller {

    private final Emp_Servics empServics;

    public Emp_Controller(Emp_Servics empServics) {
        this.empServics = empServics;
    }

    @PostMapping("/employe")
    public Emp_Entity employ(@RequestBody Emp_Request request) {

        System.out.println("Received request: " + request);

        if (request == null ||
                request.description() == null ||
                request.description().isBlank()) {

            throw new IllegalArgumentException(
                    "Request body must contain a description field"
            );
        }

        return empServics.employee(request.description());
    }
}