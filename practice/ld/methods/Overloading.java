class Overloading {
  public static class Test1 {
    public void t() {
      System.out.println("Hey1");
    }

    public void t(Integer s) {
      System.out.println("Hey1");
    }
  }

  public static class Test2 extends Test1 {
    @Override
    public void t() {
      System.out.println("Hey2");
    }
  }

  public static void main(String[] args) {
    Test2 t = new Test2();
    t.t();
    t.t(1);
  }
}
