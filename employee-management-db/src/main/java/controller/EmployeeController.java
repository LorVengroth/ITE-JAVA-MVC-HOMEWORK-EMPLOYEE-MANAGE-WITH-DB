package controller;

import dto.request.EmployeeCreateRequest;
import dto.response.EmployeeCreateResponse;
import service.EmployeeService;
import view.EmployeeView;

public class EmployeeController {

    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController(EmployeeView view, EmployeeService service) {
        this.view = view;
        this.service = service;
    }

    public void create() {
        try {
            EmployeeCreateRequest request = view.createEmployee();

            EmployeeCreateResponse response = service.createEmployee(request);

            view.displayEmployeeResponse(response , "Created Employee");
        } catch (RuntimeException e) {
            System.out.println("[!] " + e.getMessage());
        }

    }
    public void update() {
        try {
            Long id = view.inputId();
            EmployeeCreateRequest request = view.createEmployee();
            EmployeeCreateResponse response = service.updateEmployee(id, request);
            view.displayEmployeeResponse(response , "Updated Employee");
        } catch (RuntimeException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }
    public void getAll() {
        try {
            view.displayEmployeeList(
                    service.getAllEmployees()
            );
        } catch (RuntimeException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }
    public void getById() {
        try {
            Long id = view.inputId();
            EmployeeCreateResponse response = service.getEmployeeById(id);
            view.displayEmployeeResponse(response , "Employee Details");
        } catch (RuntimeException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }
    public void delete(){
        try {
            Long id = view.inputId();
            service.deleteEmployee(id);
            System.out.println("[+] Employee deleted successfully");
        } catch (RuntimeException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    public void start(){
        while(true){
            int option = view.showMenuAndOption();

            if ( option == 0){
                System.out.println("  Exit...");
                return;
            }

            switch (option){
                case 1 -> create();
                case 2 -> update();
                case 3 -> getAll();
                case 4 -> getById();
                case 5 -> delete();
                default -> System.out.println("Invalid option!");


            }
        }
    }

}
