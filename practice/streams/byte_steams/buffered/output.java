import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class BOutput {

  static void BwriteFileUsingByteStream() throws IOException {
    try (
        FileOutputStream fs = new FileOutputStream("buffered_write_example.txt");
        BufferedOutputStream bs = new BufferedOutputStream(fs);) {

      byte[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0 };
      bs.write(a[0]);

      bs.write(a);

      bs.flush();

    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws IOException {
    BwriteFileUsingByteStream();
  }
}
