package com.cognizant.ormlearn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.cognizant.ormlearn.model.Department;
import com.cognizant.ormlearn.model.Employee;
import com.cognizant.ormlearn.service.DepartmentService;
import com.cognizant.ormlearn.service.EmployeeService;

@SpringBootApplication
public class OrmLearnApplication {

    private static EmployeeService employeeService;
    private static DepartmentService departmentService;

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(OrmLearnApplication.class, args);

        employeeService = context.getBean(EmployeeService.class);
        departmentService = context.getBean(DepartmentService.class);

        testAddEmployee();
    }

    private static void testAddEmployee() {

        System.out.println("Start");

        Department department = departmentService.get(1);

        Employee employee = new Employee();
        employee.setName("David");
        employee.setSalary(60000);
        employee.setPermanent(true);
        employee.setDepartment(department);

        employeeService.save(employee);

        System.out.println("Employee Added Successfully");

        System.out.println("End");
    }
}