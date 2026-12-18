import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

class BInput {

  static void BreadFileUsingByteStream() throws IOException {
    try (
        FileInputStream fs = new FileInputStream("read.txt");
        BufferedInputStream bs = new BufferedInputStream(fs);) {
      int x;
      while ((x = bs.read()) != -1) {
        System.out.println(x);
      }
    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();
    }
  }

  static void testingAllMethodsByInputStream() {
    try (
        FileInputStream fs = new FileInputStream("read.txt");
        BufferedInputStream bs = new BufferedInputStream(fs);) {
      int x = bs.read();
      System.out.println(x);

      byte[] b = new byte[21];
      x = bs.read(b);

      bs.skip(21);

    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws IOException {
    BreadFileUsingByteStream();
    testingAllMethodsByInputStream();
  }
}
