package q2;
import java.io.*;
public class WriteOld {
    public static void main(String[] args) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("employee.dat"))) {
            out.writeObject(new Employee(7001, "Nora Patel", 72000.0));
        }
        System.out.println("Wrote employee.dat using the original Employee class.");
    }
}
