import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class SerExample {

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
    Ser_test obj = new Ser_test();
    obj.name = "baltej";
    obj.roll = 21;

    try (FileOutputStream fos = new FileOutputStream(new File("./f.bin"));
        ObjectOutputStream oobj = new ObjectOutputStream(fos);) {
      oobj.writeObject(obj);
      oobj.writeUTF("Hello there, this is a UTF string");
      oobj.flush();
    } catch (Exception e) {
      e.printStackTrace();
      // System.out.print(e.getMessage());
    }
  }
}
