package in.tezz.employee_management_service.service;


import in.tezz.employee_management_service.entity.Employee;
import in.tezz.employee_management_service.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }



    public void addEmployee(Employee employee){

        employeeRepository.save(employee);
    }


    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(int id){
        Optional<Employee> employeeOptional= employeeRepository.findById(id);

        if(employeeOptional.isPresent()){
            return employeeOptional.get();
        }
        return null;
    }


    public void updateEmployee( int id ,Employee updatedEmp){
        Optional<Employee> employeeOptional= employeeRepository.findById(id);
        if(employeeOptional.isPresent()){
            Employee employee = employeeOptional.get();
            employee.setName(updatedEmp.getName());
            employee.setDepartment(updatedEmp.getDepartment());
            employee.setSalary(updatedEmp.getSalary());

            employeeRepository.save(employee);

        }else{
            System.out.println("Employee not found");
        }
    }


    public void deleteEmployee(int id){
        employeeRepository.deleteById(id);

    }

    public List<Employee> getEmployeeByDepartment(String department){

        return employeeRepository.findByDepartment(department);
    }

    public void incrementSalary(int id, int percentage){
        Optional<Employee> employeeOptional= employeeRepository.findById(id);
        if(employeeOptional.isPresent()){

            Employee employee = employeeOptional.get();
             double salary = employee.getSalary();
             double increment =  salary * percentage / 100;
             employee.setSalary(salary + increment);

             employeeRepository.save(employee);

        }else {
            System.out.println("Employee not found");
        }

    }

}
