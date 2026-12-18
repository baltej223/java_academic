import java.io.*;

class Output {
  static void outputCharStream() throws Exception {

    CharArrayWriter cw = new CharArrayWriter();

    cw.write("Hello ");
    cw.write("Baltej");

    System.out.println(cw.toString());
    cw.close();
  }

  static void main(String[] args) throws Exception {
    outputCharStream();
  }
}
