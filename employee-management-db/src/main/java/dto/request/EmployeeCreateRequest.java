package dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


public record EmployeeCreateRequest(
        String firstName ,
        String lastName ,
        Double Salary ,
        LocalDate hireDate
) {


}
