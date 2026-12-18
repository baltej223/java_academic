import java.io.*;
import java.util.*;

public class SerializationLab9 {
    private static final String DATA = "students.dat";

    static class Student implements Serializable {
        private static final long serialVersionUID = 1L;
        int studentId; String name, department; double cgpa;
        Student(int id, String name, String department, double cgpa) {
            this.studentId=id; this.name=name; this.department=department; this.cgpa=cgpa;
        }
        public String toString() { return studentId+" | "+name+" | "+department+" | CGPA "+cgpa; }
    }

    static class Course implements Serializable {
        private static final long serialVersionUID = 1L;
        String code, title;
        Course(String code, String title) { this.code=code; this.title=title; }
        public String toString() { return code+" - "+title; }
    }
    static class Faculty implements Serializable {
        private static final long serialVersionUID = 1L;
        String name; List<Course> courses = new ArrayList<>();
        Faculty(String name, Course... courses) { this.name=name; this.courses.addAll(Arrays.asList(courses)); }
    }
    static class Department implements Serializable {
        private static final long serialVersionUID = 1L;
        String name; List<Faculty> faculty = new ArrayList<>();
        Department(String name, Faculty... faculty) { this.name=name; this.faculty.addAll(Arrays.asList(faculty)); }
    }

    static class UserAccount implements Serializable {
        private static final long serialVersionUID = 1L;
        int userId; String username; transient String password;
        static int loginCount;
        UserAccount(int id, String username, String password) { userId=id; this.username=username; this.password=password; }
    }

    static class Patient implements Serializable {
        private static final long serialVersionUID = 1L;
        String name; transient Doctor doctor;
        Patient(String name) { this.name=name; }
    }
    static class Doctor implements Serializable {
        private static final long serialVersionUID = 1L;
        String name; transient Patient patient;
        Doctor(String name) { this.name=name; }
        private void writeObject(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            out.writeObject(patient);
        }
        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject();
            patient=(Patient)in.readObject();
            if (patient != null) patient.doctor=this;
        }
    }

    public static void main(String[] args) {
        try {
            question1(); question3(); question4(); question5();
            System.out.println("\nQuestion 2: see q2/v1 and q2/v2 for the two-stage compatibility demonstration.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Serialization error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void question1() throws IOException, ClassNotFoundException {
        List<Student> students = Arrays.asList(
            new Student(101,"Asha","Computer Science",3.8),
            new Student(102,"Ravi","Mathematics",3.6),
            new Student(103,"Mina","Physics",3.9));
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA))) {
            out.writeInt(students.size());
            for (Student s : students) out.writeObject(s);
        }
        System.out.println("Q1: Deserialized students");
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(DATA))) {
            int count=in.readInt();
            for (int i=0; i<count; i++) System.out.println(in.readObject());
        }
    }

    private static void question3() throws IOException, ClassNotFoundException {
        Course shared = new Course("CS201","Data Structures");
        Department d = new Department("Computing",
            new Faculty("Dr. Iyer", shared, new Course("CS101","Programming I")),
            new Faculty("Dr. Khan", shared));
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("department.dat"))) { out.writeObject(d); }
        Department copy;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("department.dat"))) { copy=(Department)in.readObject(); }
        System.out.println("\nQ3: "+copy.name);
        for (Faculty f : copy.faculty) {
            System.out.println("  Faculty: "+f.name);
            for (Course c : f.courses) System.out.println("    Course: "+c);
        }
        System.out.println("Shared course identity preserved: "+
            (copy.faculty.get(0).courses.get(0) == copy.faculty.get(1).courses.get(0)));
    }

    private static void question4() throws IOException, ClassNotFoundException {
        UserAccount.loginCount=7;
        UserAccount account=new UserAccount(501,"student1","secret");
        try (ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("account.dat"))) { out.writeObject(account); }
        UserAccount.loginCount=12; // static state belongs to the currently running class
        UserAccount restored;
        try (ObjectInputStream in=new ObjectInputStream(new FileInputStream("account.dat"))) { restored=(UserAccount)in.readObject(); }
        System.out.println("\nQ4: id="+restored.userId+", username="+restored.username+
            ", password="+restored.password+", loginCount="+UserAccount.loginCount);
        System.out.println("Transient password defaults to null; static loginCount remains the current class value (12).");
    }

    private static void question5() throws IOException, ClassNotFoundException {
        Doctor doctor=new Doctor("Dr. Sen"); Patient patient=new Patient("Patient Lee");
        doctor.patient=patient; patient.doctor=doctor;
        try (ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("hospital.dat"))) { out.writeObject(doctor); }
        Doctor restored;
        try (ObjectInputStream in=new ObjectInputStream(new FileInputStream("hospital.dat"))) { restored=(Doctor)in.readObject(); }
        System.out.println("\nQ5: "+restored.name+" treats "+restored.patient.name);
        System.out.println("Circular references restored: "+(restored.patient.doctor == restored));
    }
}
