package net.vujovic.spingboot.controller;

import net.vujovic.spingboot.model.Employee;
import net.vujovic.spingboot.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
        return new ResponseEntity<Employee>(employeeService.saveEmployee(employee), HttpStatus.CREATED);
    }//Zelimo vratiti http status 201 da bi dobili i sadrzaj koji smo dodali u Json-u

    @GetMapping
    public List<Employee> getAllEMployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") long employeeId){
        return new ResponseEntity<Employee>(employeeService.getEmployeeById(employeeId), HttpStatus.OK);

    }

    @PutMapping("{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable("id") long id, @RequestBody Employee employee){

        return new ResponseEntity<Employee>(employeeService.updateEmployee(employee,id), HttpStatus.OK);

    }

    //Sada idemo na delete employee Rest API
    @DeleteMapping("{id}")
    //Primjer zahtjeva kojeg salje korisnik: http://localhost:8080/api/employees/1
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") long id){
        employeeService.deleteEMployee(id);

        return new ResponseEntity<String>("Employee deleted successfully!", HttpStatus.OK);
    }

}
