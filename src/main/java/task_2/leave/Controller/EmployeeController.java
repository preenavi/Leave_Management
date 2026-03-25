package task_2.leave.Controller;

import task_2.leave.Entity.Employee;
import task_2.leave.Repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    // 🔥 Create employee
    @PostMapping
    public Employee createEmployee(@RequestBody Employee emp) {
        return repo.save(emp);
    }

    // 🔥 Get all employees
    @GetMapping
    public List<Employee> getAll() {
        return repo.findAll();
    }

    // 🔥 Get employee by ID (ADD THIS)
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
}