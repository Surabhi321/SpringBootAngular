package com.example.SpringBootAngular.service;

import com.example.SpringBootAngular.model.Employee;
import com.example.SpringBootAngular.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpService {

    @Autowired
    private EmployeeRepo Emprepo;


    public List<Employee> getAllEmployees() {
        return Emprepo.findAll();
    }

//    public Employee getProductById(int id) {
//        return Emprepo.findAllById(id).orElse();
//    }
    public Employee getProductById(int id) {
        Optional<Employee> employee = Emprepo.findById(id);
        return employee.orElse(null); // or throw a custom exception
    }


    public Employee addBook(Employee emp) {
        return Emprepo.save(emp);
    }

    public List<Employee> getByName(String name) {
        return Emprepo.findByName(name);
    }

    public Employee updateEmp(Employee emp) {
        return Emprepo.save(emp);
    }

    public void deleteEmp(Integer id) {
        Emprepo.deleteById(id);
    }
}
