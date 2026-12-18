import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.List;

class Employee implements Serializable {
  private static final long serialVersionUID = 1L;

  private final int employeeId;
  private final String name;
  private final String department;
  private final double salary;

  Employee(int employeeId, String name, String department, double salary) {
    this.employeeId = employeeId;
    this.name = name;
    this.department = department;
    this.salary = salary;
  }

  @Override
  public String toString() {
    return "Employee ID: " + employeeId
        + ", Name: " + name
        + ", Department: " + department
        + ", Salary: " + String.format("%.2f", salary);
  }
}

public class Q3 {
  private static final String DEFAULT_FILE = "employees.ser";

  private static void serializeEmployees(String fileName, List<Employee> employees)
      throws IOException {
    try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName))) {
      output.writeObject(employees);
    }
  }

  @SuppressWarnings("unchecked")
  private static List<Employee> deserializeEmployees(String fileName)
      throws IOException, ClassNotFoundException {
    try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName))) {
      return (List<Employee>) input.readObject();
    }
  }

  public static void main(String[] args) {
    String fileName = args.length > 0 ? args[0] : DEFAULT_FILE;

    List<Employee> employees = List.of(
        new Employee(1001, "emp1", "Engineering", 75000.00),
        new Employee(1002, "em2", "Human Resources", 68000.00),
        new Employee(1003, "em3", "Finance", 72000.00));

    try {
      serializeEmployees(fileName, employees);
      System.out.println("Employee records serialized to " + fileName);

      List<Employee> retrievedEmployees = deserializeEmployees(fileName);
      System.out.println("\nEmployee records retrieved from file:");
      for (Employee employee : retrievedEmployees) {
        System.out.println(employee);
      }
    } catch (EOFException exception) {
      System.err.println("The serialized file is incomplete: "
          + exception.getMessage());
    } catch (IOException exception) {
      System.err.println("Serialization file operation failed: "
          + exception.getMessage());
    } catch (ClassNotFoundException exception) {
      System.err.println("Employee class could not be found: "
          + exception.getMessage());
    }
  }
}
