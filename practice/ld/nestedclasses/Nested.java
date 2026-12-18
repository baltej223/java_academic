class Nested {

  public static class Car {
    private int EngineNumber;
    private String model = "Merc";

    public class Engine {
      Engine(int num) {
        EngineNumber = num;
      }
    }

    public void run() {
      System.out.println(model + " EngineNumber: " + this.EngineNumber + " is running.");
    }
  }

  public static void main(String[] args) {
    Car mycar = new Car();
    Car.Engine myCarEngine = mycar.new Engine(2142);
    mycar.run();
  }

}
