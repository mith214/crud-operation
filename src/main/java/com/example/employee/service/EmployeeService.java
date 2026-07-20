package com.example.employee.service;
import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    public List<Employee> getAll() { return repo.findAll(); }
    public Employee getById(Long id) { return repo.findById(id).orElse(null); }
    public Employee create(Employee e) { return repo.save(e); }
    public Employee update(Long id, Employee e) {
        e.setId(id);
        return repo.save(e);
    }
    public void delete(Long id) { repo.deleteById(id); }
}