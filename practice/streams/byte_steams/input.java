import java.io.FileInputStream;
import java.io.IOException;

class Input {

  static void readFileUsingByteStream() throws IOException {
    try (FileInputStream fs = new FileInputStream("read.txt");) {
      int x;
      while ((x = fs.read()) != -1) {
        System.out.println(x);
      }
    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();

    }
  }

  static void readFileUsingByteStreamClosesUsingFinally() throws IOException {
    FileInputStream fs = null;
    try {
      fs = new FileInputStream("read.txt");
      int x;
      while ((x = fs.read()) != -1) {
        System.out.println(x);
      }
    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();
    } finally {
      try {
        if (fs != null) {
          fs.close();
        }
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }

  static void main(String[] args) throws IOException {
    readFileUsingByteStream();
    readFileUsingByteStreamClosesUsingFinally();
  }
}
