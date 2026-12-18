package q2;
import java.io.Serializable;
public class Employee implements Serializable {
    private static final long serialVersionUID = 42L;
    public int employeeId;
    public String name;
    public double salary;
    public Employee(int id, String name, double salary) { this.employeeId=id; this.name=name; this.salary=salary; }
}
