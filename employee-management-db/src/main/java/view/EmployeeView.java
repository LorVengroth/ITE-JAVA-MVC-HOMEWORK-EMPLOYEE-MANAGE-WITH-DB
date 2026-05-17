package view;

import dto.request.EmployeeCreateRequest;
import dto.response.EmployeeCreateResponse;
import exception.EmployeeException;
import model.Employee;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;
import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {

    private final Scanner scanner = new Scanner(System.in);

    public EmployeeCreateRequest createEmployee() {
        System.out.println("=== [[ Employee Creation ]] ===");

        String firstName = getStringInput(scanner , "[+] Input First Name : ");

        String lastName = getStringInput(scanner , "[+] Input Last Name : ");

//        System.out.print("[+] Input Salary: ");
//        Double salary = Double.parseDouble(scanner.nextLine());

        Double salary = getDoubleInput(scanner, "[+] Input Salary : ");

//        System.out.print("[+] Input Hire Date(yyyy-MM-dd): ");
//        String hireDate = scanner.nextLine();
//
//        String[] parts = hireDate.split("-");
//        int year = Integer.parseInt(parts[0]);
//        int month = Integer.parseInt(parts[1]);
//        int dayOfMonth = Integer.parseInt(parts[2]);
//
//        LocalDate hire = LocalDate.of(year, month, dayOfMonth);

        LocalDate hire = getDateTimeInput(scanner , "[+] Input Hire Date(yyyy-MM-dd)");


        return new EmployeeCreateRequest(
                firstName, lastName, salary, hire
        );
    }

    public void displayEmployeeResponse(EmployeeCreateResponse response , String context){
        Table table = new Table(
                3,
                BorderStyle.CLASSIC
        );

        table.addCell(context , 3);
        table.addCell("ID");
        table.addCell(response.id().toString() , 2);

        table.addCell("firstName");
        table.addCell(response.firstName() ,2 );

        table.addCell("LastName");
        table.addCell(response.lastName() ,2);

        table.addCell("salary");
        table.addCell(response.salary().toString() + "$" ,2);

        table.addCell("hireDate");
        table.addCell(response.hireDate().toString());

        System.out.println(table.render());

    }

    public void displayEmployeeList(List<EmployeeCreateResponse> responses){
        Table table = new Table(
5 , BorderStyle.CLASSIC
        );

        if (responses.isEmpty()){
            System.out.println("""
                     --------[There are no data yet]--------
                    """);
            return ;
        }

        String[] columns = {
                "ID" , "First Name" , "Last Name" , "Salary" , "Hire Date"
        };

        for (String column : columns){
            table.addCell(column);
        }

        responses.forEach(
                user -> {
                    table.addCell(user.id().toString());
                    table.addCell(user.firstName());
                    table.addCell(user.lastName());
                    table.addCell(user.salary().toString() + "$");
                    table.addCell(user.hireDate().toString());
                }
        );

        System.out.println(table.render());
    }

    public int showMenuAndOption() {
        System.out.println(
                """
                [+]     Employee Management     [+]
                1. Create Employee
                2. Update Employee
                3. Get All Employees
                4. Get Employee By ID
                5. Delete Employee By ID
                0. Exit
                """);
        System.out.println("[-] Choose option ( 1 -> 5 )");
        return Integer.parseInt(scanner.nextLine());
    }

    private String getStringInput(Scanner sc , String context){
        while(true){
            System.out.print(context);
            String input = sc.nextLine();
            if(input.isBlank() || !input.matches("[A-Za-z]{2,}")){
                System.out.println("Invalid Input. Try again.");
            }else {
                return input;
            }
        }
    }

    private Double getDoubleInput(Scanner sc , String context){
        while(true){
            System.out.println(context);
            try {
               Double salary = Double.parseDouble(sc.nextLine());
               if (salary < 0){
                   System.out.println("Salary can not be negative");
                   continue;
               }
               return salary ;
            } catch (NumberFormatException e){
                System.out.println("Invalid Input !! Input Number only");
            }
        }
    }

    private LocalDate getDateTimeInput(Scanner sc , String context){
        while(true){
            System.out.println(context);
            String input = sc.nextLine();

            if (!input.matches("^\\d{4}-\\d{2}-\\d{2}$")){
                System.out.println("Invalid Format for yyyy-MM-dd");
            }else {
               LocalDate result = LocalDate.parse(input);
               if ( result.isAfter(LocalDate.now()) ){
                   System.out.println("Cannot Hire employee from the future");
               }else {
                   return  result ;
            }
            }

        }
    }

    public Long inputId() {
        while(true){
            System.out.println("[+] Input ID :");
            try {
                return Long.parseLong(scanner.nextLine());
            }catch ( NumberFormatException e ){
                System.out.println("Invalid ID format. Please input number");
            }
        }
    }



}

