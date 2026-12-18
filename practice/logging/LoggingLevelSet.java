import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.Handler;

class LoggingLevelSet {
  private static final Logger lg = Logger.getLogger(LoggingLevelSet.class.getName());

  static class LogginTest {
    void pr() {
      lg.info("hey");
    }
  }

  static void main(String[] args) {
    lg.setLevel(Level.FINE);
    LogginTest lt = new LogginTest();
    lt.pr();

    lg.warning("shit");
    lg.fine("FINE shit"); // ignored.

    // here I still will not be able to see the logs, cause the console handler also
    // have its own
    // loggin level
    //

    // fix like this.
    for (Handler h : Logger.getLogger("").getHandlers()) {
      h.setLevel(Level.FINEST);
    }
    lg.fine("FINE shit");
  }
}
