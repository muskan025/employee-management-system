package com.javacodes.ems_backend.service.impl;

import com.javacodes.ems_backend.dto.EmployeeDto;
import com.javacodes.ems_backend.entity.Employee;
import com.javacodes.ems_backend.mapper.EmployeeMapper;
import com.javacodes.ems_backend.repository.EmployeeRepository;
import com.javacodes.ems_backend.service.EmployeeService;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmlpoyee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }
}
