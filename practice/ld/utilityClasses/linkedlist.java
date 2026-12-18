import java.util.*;

class linkedlist {
  public static void linked() {
    LinkedList<Integer> list = new LinkedList<Integer>();
    list.add(21);
    list.add(22);
    list.set(1, 25);
    System.out.println(list);
  }

  public static void main(String[] args) {
    linked();
  }
}
