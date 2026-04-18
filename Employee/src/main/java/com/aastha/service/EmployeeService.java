package com.aastha.service;

import com.aastha.entity.Employee;
import com.aastha.repo.EmpRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private EmpRepo empRepo;

    public EmployeeService(EmpRepo empRepo) {
        this.empRepo = empRepo;
        System.out.println(this.empRepo.getClass().getName());
    }


    public void saveEmployee() {
        Employee emp1 = new Employee();

        emp1.setEmpId(101);
        emp1.setEmpName("Elii");
        emp1.setEmpGender("female");
        emp1.setEmpSalary(20000.00);
        emp1.setEmpDep("Development");
        empRepo.save(emp1);
    }

    public void saveMultipleEmployees(){

        Employee emp1 = new Employee();
        emp1.setEmpId(101);
        emp1.setEmpName("Elii");
        emp1.setEmpGender("Female");
        emp1.setEmpSalary(20000.00);
        emp1.setEmpDep("Development");
        empRepo.save(emp1);

        Employee emp2 = new Employee();
        emp2.setEmpId(102);
        emp2.setEmpName("Rahul");
        emp2.setEmpGender("Male");
        emp2.setEmpSalary(30000.00);
        emp2.setEmpDep("Testing");
        empRepo.save(emp2);

        Employee emp3 = new Employee();
        emp3.setEmpId(103);
        emp3.setEmpName("Sneha");
        emp3.setEmpGender("Female");
        emp3.setEmpSalary(25000.00);
        emp3.setEmpDep("HR");
        empRepo.save(emp3);

        Employee emp4 = new Employee();
        emp4.setEmpId(104);
        emp4.setEmpName("Amit");
        emp4.setEmpGender("Male");
        emp4.setEmpSalary(40000.00);
        emp4.setEmpDep("Management");
        empRepo.save(emp4);

        Employee emp5 = new Employee();
        emp5.setEmpId(105);
        emp5.setEmpName("Priya");
        emp5.setEmpGender("Female");
        emp5.setEmpSalary(35000.00);
        emp5.setEmpDep("Support");
        empRepo.save(emp5);


      List<Employee>employeeList=Arrays.asList(emp2,emp3,emp4,emp5);
      empRepo.saveAll(employeeList);
    }


//multiple employee data
    public void getEmps(){
        List<Integer>empId=Arrays.asList(101,105);
        Iterable<Employee>itr=empRepo.findAllById(empId);
        itr.forEach(System.out::println);
    }
//all data
    public void getEmpWithSort(String column){

        Sort sort=Sort.by(column).descending();
        Iterable<Employee>findAll=empRepo.findAll(sort);
        findAll.forEach(System.out::println);
    }

    public void getEmp(){
        Optional<Employee>findById=empRepo.findById(103);
        if(findById.isPresent()){
           Employee emp= findById.get();
            System.out.println(emp);
        }
    }
public void getEmpsByDept(String dept){
        List<Employee>emps=empRepo.findByempDep(dept);
        emps.forEach(System.out::println);
}
public void getEmpsByGender(String gender){
        List<Employee>emps=empRepo.findByempGender(gender);
        emps.forEach(System.out::println);
}

public void getEmpsByempGenderAndempDep(String gender,String dep){
        List<Employee>emps=empRepo.findByEmpGenderAndEmpDep(gender,dep);
        emps.forEach(System.out::println);
}

public void getEmpsWithPagination(int pageSize,int pageNo){

   PageRequest of= PageRequest.of(0,pageSize);
    Page<Employee>findAll =empRepo.findAll(of);
    List<Employee>content=findAll.getContent();
    content.forEach(System.out::println);
}


}




