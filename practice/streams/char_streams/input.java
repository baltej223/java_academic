import java.io.*;

class Input {
  static void inputCharStream() throws Exception {
    File f = new File("./read.txt");
    if (!f.exists()) {
      throw new FileNotFoundException();
    }
    int ch;
    try (FileReader fr = new FileReader(f);) {
      while ((ch = fr.read()) != -1) {
        System.out.print((char) ch);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws Exception {
    inputCharStream();
  }
}
