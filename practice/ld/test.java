class Test {
  void show(int x) {
    System.out.println("int");
  }

  void show(Integer x) {
    System.out.println("Integer");
  }

  public static void main(String[] args) {
    new Test().show(10);
  }
}
