import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SocketHandler;
import java.util.logging.SimpleFormatter;
import java.util.logging.XMLFormatter;

class LoggingHello {
  private static final Logger lg = Logger.getLogger(LoggingHello.class.getName());

  static class LogginTest {
    void pr() {
      lg.info("hey");
    }
  }

  static void main(String[] args) throws Exception {
    LogginTest lt = new LogginTest();
    ConsoleHandler ch = new ConsoleHandler();
    ch.setFormatter(new XMLFormatter());
    FileHandler fh = new FileHandler("logs.log");
    fh.setFormatter(new SimpleFormatter());
    // SocketHandler sh = new SocketHandler();

    lg.addHandler(ch);
    lg.addHandler(fh);
    lg.setUseParentHandlers(false);

    lt.pr();

    lg.warning("shit");
  }
}
