import java.util.*;

class Hashset {
  public static void Hashed() {
    HashSet<String> list = new HashSet<String>();
    list.add("String1");
    list.add("String2");
    list.add("String2");
    System.out.println(list);
  }

  public static void main(String[] args) {
    Hashed();
  }
}
