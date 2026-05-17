package repository;

import config.DbConnection;
import model.Employee;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeRepository {

    public void save(Employee employee){
        String sql = """
                INSERT INTO employees (first_name, last_name, salary, hire_date)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setDouble(3, employee.getSalary());
            statement.setDate(4, Date.valueOf(employee.getHireDate()));

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    employee.setId(keys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot save employee: " + e.getMessage(), e);
        }
    }

    public List<Employee> findAll(){
        String sql = """
                SELECT id, first_name, last_name, salary, hire_date
                FROM employees
                ORDER BY id
                """;
        List<Employee> employees = new ArrayList<>();

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                employees.add(mapRow(resultSet));
            }
            return employees;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot get employees: " + e.getMessage(), e);
        }
    }

    public Boolean existById(Long id){
        String sql = "SELECT EXISTS (SELECT 1 FROM employees WHERE id = ?)";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                return resultSet.getBoolean(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot check employee ID: " + e.getMessage(), e);
        }
    }

    public Optional<Employee> findById(Long id) {
        String sql = """
                SELECT id, first_name, last_name, salary, hire_date
                FROM employees
                WHERE id = ?
                """;

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot get employee by ID: " + e.getMessage(), e);
        }
    }

    public void update(Long id, Employee employee) {
        String sql = """
                UPDATE employees
                SET first_name = ?, last_name = ?, salary = ?, hire_date = ?
                WHERE id = ?
                """;

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setDouble(3, employee.getSalary());
            statement.setDate(4, Date.valueOf(employee.getHireDate()));
            statement.setLong(5, id);

            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("Employee not found");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot update employee: " + e.getMessage(), e);
        }
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("Employee not found");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot delete employee: " + e.getMessage(), e);
        }
    }

    private Employee mapRow(ResultSet resultSet) throws SQLException {
        return new Employee(
                resultSet.getLong("id"),
                resultSet.getString("first_name"),
                resultSet.getString("last_name"),
                resultSet.getDouble("salary"),
                resultSet.getDate("hire_date").toLocalDate()
        );
    }
}
