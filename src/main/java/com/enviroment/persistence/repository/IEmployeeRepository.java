package com.enviroment.persistence.repository;

import com.enviroment.persistence.entity.Employee;
import org.springframework.data.repository.CrudRepository;

public interface IEmployeeRepository extends CrudRepository<Employee,Long> {
}
