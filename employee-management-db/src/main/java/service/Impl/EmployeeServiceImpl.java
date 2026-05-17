package service.Impl;


import dto.request.EmployeeCreateRequest;
import dto.response.EmployeeCreateResponse;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.Employee;
import repository.EmployeeRepository;
import service.EmployeeService;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public EmployeeCreateResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException {


        Employee employee = mapper.fromEmployeeCreateRequest(request);

        repository.save(employee);

        return mapper.toEmployeeResponse(employee);
    }

    @Override
    public List<EmployeeCreateResponse> getAllEmployees() throws EmployeeException {

//        if (repository.findAll().isEmpty()){
//            throw new EmployeeException("No Data yet ");
//        }

        return repository.findAll()
                .stream()
                .map(mapper::toEmployeeResponse)
                .toList();
    }


    @Override
    public EmployeeCreateResponse getEmployeeById(Long id) throws EmployeeException {
        return repository.findById(id)
                .map(mapper::toEmployeeResponse)
                .orElseThrow(() -> new EmployeeException("Employee not found"));
    }

    @Override
    public EmployeeCreateResponse updateEmployee(Long id, EmployeeCreateRequest request) throws EmployeeException {
        if (!repository.existById(id)) {
            throw new EmployeeException("Employee not found");
        }

        Employee employee = mapper.fromEmployeeCreateRequest(request);
        repository.update(id, employee);

        return getEmployeeById(id);
    }

    @Override
    public void deleteEmployee(Long id) throws EmployeeException {
        if (!repository.existById(id)) {
            throw new EmployeeException("Employee not found");
        }

        repository.deleteById(id);
    }
}
