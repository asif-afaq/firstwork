package MyWork.example.mywork.controller;

import MyWork.example.mywork.entity.EmployeeEntity;
import MyWork.example.mywork.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {


//    @GetMapping(path = "/getSecretMessage")
//    public String getSuperSecretMessage() {
//        return "secret message: luff0959989nonsympathiser is something that I love to say to you??? ";
//    }


    EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeRepository.findById(id).orElse(null);
    }
    
    @GetMapping
    public List<EmployeeEntity> getEmployee(@RequestParam(required = false) Integer age, @RequestParam(required = false) String sortBy) {
        return employeeRepository.findAll();
    }

    @PostMapping
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmployee) {
        return employeeRepository.save(inputEmployee);
    }

    @PutMapping
    public String updateEmployee() {
        return "Hello from put";
    }

}
