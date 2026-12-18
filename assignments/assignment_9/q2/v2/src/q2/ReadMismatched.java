package q2;
import java.io.*;
public class ReadMismatched {
    // Compile with Employee.java after changing its serialVersionUID to 43L.
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("employee.dat"))) {
            in.readObject();
        } catch (InvalidClassException e) {
            System.out.println("Expected incompatible-version failure: " + e);
        }
    }
}
