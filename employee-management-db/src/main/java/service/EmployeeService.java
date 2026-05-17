package service;

import dto.request.EmployeeCreateRequest;
import dto.response.EmployeeCreateResponse;
import exception.EmployeeException;
import java.util.List;

public interface EmployeeService {

    EmployeeCreateResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException;
    List<EmployeeCreateResponse> getAllEmployees() throws EmployeeException;
    EmployeeCreateResponse getEmployeeById(Long id ) throws EmployeeException ;
    EmployeeCreateResponse updateEmployee(Long id, EmployeeCreateRequest request) throws EmployeeException;
    void deleteEmployee(Long id) throws EmployeeException;
}
