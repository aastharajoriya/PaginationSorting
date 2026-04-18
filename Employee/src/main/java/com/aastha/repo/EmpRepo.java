package com.aastha.repo;

import com.aastha.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface EmpRepo extends JpaRepository<Employee,Integer> {

    //findby methods-----

    public List<Employee> findByempDep(String empDep);

    //2
    public List<Employee> findByempGender(String empGender);

    public List<Employee> findByEmpGenderAndEmpDep(String gender, String dep);

    //customquery
    @Query("from Employee")
    public List<Employee>getAllEmps();
//delete
    @Transactional
@Modifying
    @Query("delete from Employee where empId=:empId")
    public void deleteEmp(Integer empId);

}