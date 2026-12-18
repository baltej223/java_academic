import java.io.*;

class Output {
  static void outputCharStream() throws Exception {
    File f = new File("./char_streams_output.txt");
    f.createNewFile();
    int ch;
    try (FileWriter fr = new FileWriter(f);) {
      String[] s = {
          "This is the first string",
          "This is the second string"
      };
      fr.write(s[0]);
      fr.write(s[1]);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static void main(String[] args) throws Exception {
    outputCharStream();
  }
}
