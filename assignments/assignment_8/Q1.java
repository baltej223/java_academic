import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Student {
  private final int rollNumber;
  private final String name;
  private final String course;

  Student(int rollNumber, String name, String course) {
    this.rollNumber = rollNumber;
    this.name = name;
    this.course = course;
  }

  String toFileFormat() {
    return rollNumber + "," + name + "," + course;
  }

  @Override
  public String toString() {
    return "Roll number: " + rollNumber
        + ", Name: " + name
        + ", Course: " + course;
  }

  static Student fromFileFormat(String line) {
    String[] fields = line.split(",", -1);
    if (fields.length != 3) {
      throw new IllegalArgumentException("Invalid student record: " + line);
    }

    return new Student(
        Integer.parseInt(fields[0].trim()),
        fields[1].trim(),
        fields[2].trim());
  }
}

public class Q1 {
  private static void writeStudents(String fileName, List<Student> students)
      throws IOException {
    try (FileWriter writer = new FileWriter(fileName)) {
      for (Student student : students) {
        writer.write(student.toFileFormat());
        writer.write(System.lineSeparator());
      }
    }
  }

  private static List<Student> readStudents(String fileName) throws IOException {
    List<Student> students = new ArrayList<>();

    try (FileReader reader = new FileReader(fileName)) {
      StringBuilder record = new StringBuilder();
      int character;

      while ((character = reader.read()) != -1) {
        if (character == '\n') {
          addStudentRecord(students, record);
        } else if (character != '\r') {
          record.append((char) character);
        }
      }

      addStudentRecord(students, record);
    }

    return students;
  }

  private static void addStudentRecord(List<Student> students, StringBuilder record) {
    if (record.length() > 0) {
      students.add(Student.fromFileFormat(record.toString()));
      record.setLength(0);
    }
  }

  private static void copyBinaryFile(String sourceFile, String destinationFile)
      throws IOException {
    try (FileInputStream input = new FileInputStream(sourceFile);
        FileOutputStream output = new FileOutputStream(destinationFile)) {
      byte[] buffer = new byte[4096];
      int bytesRead;

      while ((bytesRead = input.read(buffer)) != -1) {
        output.write(buffer, 0, bytesRead);
      }
    }
  }

  private static void createSampleBinaryFile(String fileName) throws IOException {
    try (FileOutputStream output = new FileOutputStream(fileName)) {
      output.write(new byte[] { 0x00, 0x01, 0x02, 0x7F, (byte) 0xFF });
    }
  }

  public static void main(String[] args) {
    String studentFile = "students.txt";
    String binarySource = args.length > 0 ? args[0] : "source.bin";
    String binaryCopy = args.length > 1 ? args[1] : "source-copy.bin";

    List<Student> students = List.of(
        new Student(101, "Student 1", "CS"),
        new Student(102, "Student 2", "IT"),
        new Student(103, "Student 3", "Elc"));

    try {
      writeStudents(studentFile, students);
      System.out.println("Student records written to " + studentFile);

      System.out.println("\nStudent records read from file:");
      for (Student student : readStudents(studentFile)) {
        System.out.println(student);
      }

      if (args.length == 0) {
        createSampleBinaryFile(binarySource);
      }
      copyBinaryFile(binarySource, binaryCopy);
      System.out.println("\nBinary file copied from "
          + binarySource + " to " + binaryCopy);
    } catch (IOException | IllegalArgumentException exception) {
      System.err.println("File operation failed: " + exception.getMessage());
    }
  }
}
