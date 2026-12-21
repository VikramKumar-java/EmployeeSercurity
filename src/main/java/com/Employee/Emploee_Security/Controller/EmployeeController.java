package com.Employee.Emploee_Security.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    // Anyone authenticated can access this endpoint
    @GetMapping("/profile")
    public String getProfile() {
        return "Welcome! You are successfully authenticated.";
    }

    // Only users with EMPLOYEE_READ permission
    @PreAuthorize("hasAuthority('EMPLOYEE_READ')")
    @GetMapping("/read")
    public String readEmployee() {
        return "You have permission to READ employee details.";
    }

    // Only users with EMPLOYEE_UPDATE permission
    @PreAuthorize("hasAuthority('EMPLOYEE_UPDATE')")
    @PutMapping("/update")
    public String updateEmployee() {
        return "You have permission to UPDATE employee details.";
    }

    // Only users with EMPLOYEE_DELETE permission
    @PreAuthorize("hasAuthority('EMPLOYEE_DELETE')")
    @DeleteMapping("/delete")
    public String deleteEmployee() {
        return "You have permission to DELETE employee details.";
    }

    // Only ADMIN role
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminAccess() {
        return "Welcome Admin! You have ADMIN access.";
    }
}