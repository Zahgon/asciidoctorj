package org.asciidoctor.jruby.log.internal;

import org.asciidoctor.log.LogHandler;
import org.asciidoctor.log.LogRecord;
import org.asciidoctor.log.Severity;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JULLogHandler implements LogHandler {

    private final static String LOGGER_NAME = "asciidoctor";

    private final static Logger LOGGER = Logger.getLogger(LOGGER_NAME);

    @Override
    public void log(LogRecord logRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Level mapSeverity(Severity severity) {
        switch(severity) {
            case DEBUG:
                return Level.FINEST;
            case INFO:
                return Level.INFO;
            case WARN:
                return Level.WARNING;
            case ERROR:
                return Level.SEVERE;
            case FATAL:
                return Level.SEVERE;
            case UNKNOWN:
            default:
                return Level.INFO;
        }
    }
}
