package net.vujovic.spingboot.repository;

import net.vujovic.spingboot.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

}
