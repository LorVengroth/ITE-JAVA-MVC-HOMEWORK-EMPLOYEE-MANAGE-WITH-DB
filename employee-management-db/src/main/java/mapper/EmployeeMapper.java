package mapper;

import dto.request.EmployeeCreateRequest;
import dto.response.EmployeeCreateResponse;
import model.Employee;

public class EmployeeMapper {
    public Employee fromEmployeeCreateRequest(EmployeeCreateRequest request){
        return new Employee(
                request.firstName(),
                request.lastName(),
                request.Salary(),
                request.hireDate()
        );
    }

    public EmployeeCreateResponse toEmployeeResponse(Employee employee){
        return new  EmployeeCreateResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getSalary(),
                employee.getHireDate()
        );
    }
}


