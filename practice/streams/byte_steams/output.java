import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

class Output {

  static void writeFileUsingByteStream() throws IOException {
    try (
        FileOutputStream fs = new FileOutputStream("write_example.txt");
        Scanner sc = new Scanner(System.in);) {
      int x;
      x = sc.nextInt();
      fs.write(x);
    } catch (IOException e) { // subclass, FileNotFoundException
      // fs.close(); // or
      e.printStackTrace();

    }
  }

  static void main(String[] args) throws IOException {
    writeFileUsingByteStream();
  }
}
