import java.io.*;

class Input {
  static void inputCharArrStream() throws Exception {
    char[] arr = { 'h', 'e', 'l', 'l', 'o' };
    int ch;
    try (CharArrayReader cr = new CharArrayReader(arr);) {
      while ((ch = cr.read()) != -1) {
        System.out.print((char) ch);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws Exception {
    inputCharArrStream();
  }
}
