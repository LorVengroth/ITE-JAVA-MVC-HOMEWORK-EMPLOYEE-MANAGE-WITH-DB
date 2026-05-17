import config.DbConnection;
import controller.EmployeeController;
import mapper.EmployeeMapper;
import repository.EmployeeRepository;
import service.EmployeeService;
import service.Impl.EmployeeServiceImpl;
import view.EmployeeView;

public class main {
    public static void main(String[] args) {
        DbConnection.initializeDatabase();

        EmployeeView view = new EmployeeView();
        EmployeeMapper mapper = new EmployeeMapper();
        EmployeeRepository repository = new EmployeeRepository();
        EmployeeService service = new EmployeeServiceImpl(repository , mapper);
        EmployeeController controller = new EmployeeController(view , service);


        controller.start();
    }
}
