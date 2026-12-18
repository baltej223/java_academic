import java.io.*;

class Input {
  static void BoutputCharStream() throws Exception {
    File f = new File("./char_write_example_buffered.txt");
    f.createNewFile();
    int ch;
    try (
        FileWriter fw = new FileWriter(f);
        BufferedWriter bw = new BufferedWriter(fw);) {

      String towrite = "This is the string which I want to write to the file using buffered writter which comes under chracter streams in java";

      bw.write(towrite);
      bw.flush();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws Exception {
    BoutputCharStream();
  }
}
