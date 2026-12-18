import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SocketHandler;
import java.util.logging.SimpleFormatter;
import java.util.logging.XMLFormatter;

import java.util.logging.Filter;
import java.util.logging.LogRecord;

import java.util.logging.Level;

class MYFilter implements Filter {
  @Override
  public boolean isLoggable(LogRecord record) {
    return record.getLevel().intValue() >= Level.WARNING.intValue();
  }
}

class FilterExample {
  private static final Logger lg = Logger.getLogger(FilterExample.class.getName());

  static class LogginTest {
    void pr() {
      lg.info("hey");
    }
  }

  static void main(String[] args) throws Exception {
    LogginTest lt = new LogginTest();
    ConsoleHandler ch = new ConsoleHandler();
    ch.setFormatter(new SimpleFormatter());
    FileHandler fh = new FileHandler("logs2.log");
    fh.setFormatter(new XMLFormatter());

    fh.setFilter(new MYFilter()); // one way
    // lambda way
    ch.setFilter(record -> record.getLevel().intValue() >= Level.WARNING.intValue());

    lg.addHandler(ch);
    lg.addHandler(fh);
    lg.setUseParentHandlers(false);

    lt.pr();

    lg.warning("shit");
  }
}
