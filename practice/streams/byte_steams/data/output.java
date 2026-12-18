import java.io.FileOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

class Output {

  static void writeFileUsingDataByteStream() throws IOException {
    try (
        FileOutputStream fs = new FileOutputStream("read.txt");
        DataOutputStream ds = new DataOutputStream(fs);) {

      int[] b = { 1, 2, 3, 5, 6, 7, 8, 9, 0 };
      ds.writeInt(b[1]);
      for (int x : b) {
        ds.writeInt(x);
      }

    } catch (IOException e) { // subclass, FileNotFoundException
      e.printStackTrace();

    }
  }

  static void main(String[] args) throws IOException {
    writeFileUsingDataByteStream();
  }
}
