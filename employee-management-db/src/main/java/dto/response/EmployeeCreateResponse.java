package dto.response;

import java.time.LocalDate;

public record EmployeeCreateResponse(
    Long id ,
    String firstName ,
    String lastName ,
    Double salary ,
    LocalDate hireDate
) {
}
