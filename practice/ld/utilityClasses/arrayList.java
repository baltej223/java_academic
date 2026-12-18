import java.util.ArrayList;

interface Listers {
  void add();

  void get();

  void set();

  void remove();

  void contains();

  void indexOf();

  void size();

  void clear();

  void addAll();
}

class arrayList {
  public static void arrlist() {
    ArrayList<Integer> list = new ArrayList<Integer>();
    list.add(21);
    list.add(22);
    list.set(1, 25);
    list.clear();
    System.out.println(list);
  }

  public static void main(String[] args) {
    arrlist();
  }
}
