package q2;
import java.io.*;
public class ReadModified {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("employee.dat"))) {
            Employee e=(Employee)in.readObject();
            System.out.println("id="+e.employeeId+", name="+e.name+", salary="+e.salary+
                ", department="+e.department+", joiningYear="+e.joiningYear);
            // New reference fields deserialize as null; new numeric fields deserialize as 0.
        }
    }
}
