package com.aastha;

import com.aastha.entity.Employee;
import com.aastha.repo.EmpRepo;
import com.aastha.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootApplication
public class EmployeeApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(EmployeeApplication.class, args);
		EmployeeService employeeService = context.getBean(EmployeeService.class);

//employeeService.saveEmployee();

//		employeeService.saveMultipleEmployees();

//		employeeService.getEmp();

//		employeeService.getEmps();

//		employeeService.getAll();

//        employeeService.getEmpsByDept("Support");

//        employeeService.getEmpsByGender("Female");
//
//employeeService.getEmpsByempGenderAndempDep("Female","Support");

//custom Query -->1
		EmpRepo empRepo = context.getBean(EmpRepo.class);

//List<Employee>allEmps=empRepo.getAllEmps();
//allEmps.forEach(System.out::println);
//custom-2
//empRepo.deleteEmp(105);
//employeeService.getEmpWithSort("empName"); //sorting

		//pagination
		employeeService.getEmpsWithPagination(2,1);
	}

}
