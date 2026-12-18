import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;

class DerExample {

  // serialisation example, I dont remember much about streams, but I will be
  // using file input strems and file output stream to pull this off.

  static class Ser_test implements Serializable {
    int roll;
    String name;

    void printfn() {
      System.out.println("Hey");
    }
  }

  public static void main(String[] args) {
    try (ObjectInputStream obj = new ObjectInputStream(new FileInputStream(new File("./f.bin")));) {
      Ser_test oo = (Ser_test) obj.readObject();

      System.out.println("roll:" + oo.roll + " name:" + oo.name);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
