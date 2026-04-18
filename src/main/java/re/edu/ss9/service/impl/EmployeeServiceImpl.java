package re.edu.ss9.service.impl;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import re.edu.ss9.dto.request.employeeRequestDto.EmployeeCreateDTO;
import re.edu.ss9.entity.Department;
import re.edu.ss9.entity.Employee;
import re.edu.ss9.exception.DuplicateResourceException;
import re.edu.ss9.exception.ResourceNotFoundException;
import re.edu.ss9.repository.DepartmentRepository;
import re.edu.ss9.repository.EmployeeRepository;
import re.edu.ss9.service.EmployeeService;

@RequiredArgsConstructor
@Service

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public Employee createEmployee(EmployeeCreateDTO employeeCreateDTO) {
        Department department = departmentRepository.findById(employeeCreateDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phòng ban"));

        if (employeeRepository.existsByEmail(employeeCreateDTO.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }

        Employee employee = Employee.builder()
                .fullName(employeeCreateDTO.getFullName())
                .email(employeeCreateDTO.getEmail())
                .phoneNumber(employeeCreateDTO.getPhoneNumber())
                .salary(employeeCreateDTO.getSalary())
                .department(department)
                .build();

        return employeeRepository.save(employee);
    }

}
