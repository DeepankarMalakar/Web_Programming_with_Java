import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class EmployeeBean implements Serializable {
    private List<Employee> employees = new ArrayList<>();

    public EmployeeBean() {
        employees.add(new Employee(1, "Ravi", 45000));
        employees.add(new Employee(2, "Sneha", 55000));
        employees.add(new Employee(3, "Amit", 50000));
    }

    public List<Employee> getEmployees() { return employees; }

    public String update() {
        // Normally update to DB; here just a confirmation
        return null;
    }
}
