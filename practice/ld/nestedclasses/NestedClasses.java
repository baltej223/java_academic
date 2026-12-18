class NestedClasses {
  public static void main(String[] args) {
    ValueContainer.Greet();
    ValueContainer vaa = new ValueContainer();
    ValueContainer.ValueHandler valha= vaa.new ValueHandler();
    valha.print();
    valha.increment();
    valha.print();
  }

  public static class ValueContainer{
    private int value;

    ValueContainer(){
      this.value = 100;
    }

    ValueContainer(int value){
      this.value = value;
    }

    public static void Greet(){
      System.out.println("Hello");
    }

    class ValueHandler {
      int get(){
        return value;
      }
      void print(){
        System.out.println(value);
      }
      void increment() {
        value++;
      }
    } 
  }
}
