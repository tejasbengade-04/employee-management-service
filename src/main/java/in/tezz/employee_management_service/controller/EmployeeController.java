package in.tezz.employee_management_service.controller;

import in.tezz.employee_management_service.entity.Employee;

import in.tezz.employee_management_service.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private List<Employee> employeeList= new ArrayList<>();

    private EmployeeService employeeService;

    public  EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addEmployee(@RequestBody Employee e)
    {
       employeeService.addEmployee(e);

       return ResponseEntity.ok("Employee added successfully");

    }

    @GetMapping("/get")
    public List<Employee> getEmployees()
    {

        return employeeService.getAllEmployees();
    }

    @GetMapping("/get/{id}")
    public Employee getEmplyeeByid(@PathVariable int id)
    {

        return employeeService.getEmployeeById(id);

    }

    @PutMapping("/update/{id}")
        public void updateEmploee(@PathVariable int id, @RequestBody Employee updatedEmp){


        employeeService.updateEmployee(id,updatedEmp);
     }

     @DeleteMapping("/delete/{id}")
     public void deleteEmployee(@PathVariable int id){

       employeeService.deleteEmployee(id);

        }

        @GetMapping("/department/{department}")

    public List<Employee> getEmployeeByDepartment(@PathVariable String department){

        return employeeService.getEmployeeByDepartment(department);
        }

        @PutMapping("/increment/{id}")
        public void incrementSalaryByPercentage(@PathVariable int id,
                                                @RequestParam int percentage){


      employeeService.incrementSalary(id , percentage);
        }





}
