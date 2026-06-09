package in.rupesh.Employee_CRUD.repository;

import in.rupesh.Employee_CRUD.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

}
