package com.example.SpringBootAngular.controller;

import com.example.SpringBootAngular.model.Employee;
import com.example.SpringBootAngular.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin
public class EmpController {
    @Autowired
    private EmpService service;

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getEmps(){
//        return service.getAllEmployees();
        return new ResponseEntity<>(service.getAllEmployees(), HttpStatus.ACCEPTED);
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getProductById(@PathVariable int id){
        Employee emp = service.getProductById(id);

        if(emp !=null){
            return new ResponseEntity<>(emp,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/employees")
    public ResponseEntity<Employee> addEmp(@RequestBody Employee emp){
        Employee empsave = service.addBook(emp);
        return new ResponseEntity<>(empsave,HttpStatus.OK);
    }

    @GetMapping("/employees/search/{name}")
    public ResponseEntity<List<Employee>> getByName(@PathVariable("name") String name){
        List<Employee> empname = service.getByName(name);
        return new ResponseEntity<>(empname,HttpStatus.OK);
    }

    @PutMapping("/employees/update")
    public ResponseEntity<Employee> updateEmp(@RequestBody Employee emp){
        Employee empsave = service.updateEmp(emp);
        return new ResponseEntity<>(empsave,HttpStatus.OK);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Employee> deleteEmp(@PathVariable("id") Integer id){
        service.deleteEmp(id);
        return ResponseEntity.ok().build();
    }

//    @PostMapping()

}
