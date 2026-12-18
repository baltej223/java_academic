import java.io.FileInputStream;
import java.io.DataInputStream;
import java.io.IOException;

class Input {

  static void readFileUsingByteStream() throws IOException {
    try (
        FileInputStream fs = new FileInputStream("read.txt");
        DataInputStream ds = new DataInputStream(fs);) {
      int x;

      try {
        while (true) {
          System.out.println(ds.readInt());
        }
      } catch (Exception e) {
        System.out.println("End of file");
      }
    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();

    }
  }

  static void main(String[] args) throws IOException {
    readFileUsingByteStream();
  }
}
