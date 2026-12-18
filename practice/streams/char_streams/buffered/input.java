import java.io.*;

class Input {
  static void BinputCharStream() throws Exception {
    File f = new File("./read.txt");
    if (!f.exists()) {
      throw new FileNotFoundException();
    }
    int ch;
    try (
        FileReader fr = new FileReader(f);
        BufferedReader br = new BufferedReader(fr);) {
      br.mark(1000);
      while ((ch = br.read()) != -1) {
        System.out.print((char) ch);
      }
      // or
      br.reset();
      String line;
      while ((line = br.readLine()) != null) {
        System.out.println("Read Line: " + line);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws Exception {
    BinputCharStream();
  }
}
