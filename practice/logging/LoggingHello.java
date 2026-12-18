import java.util.logging.Logger;

class LoggingHello {
  private static final Logger lg = Logger.getLogger(LoggingHello.class.getName());

  static class LogginTest {
    void pr() {
      lg.info("hey");
    }
  }

  static void main(String[] args) {
    LogginTest lt = new LogginTest();
    lt.pr();

    lg.warning("shit");
  }
}
