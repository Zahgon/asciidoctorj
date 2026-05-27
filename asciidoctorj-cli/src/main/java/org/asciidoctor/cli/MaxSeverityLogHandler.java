package org.asciidoctor.cli;

import org.asciidoctor.log.LogHandler;
import org.asciidoctor.log.LogRecord;
import org.asciidoctor.log.Severity;

public class MaxSeverityLogHandler implements LogHandler {

    private Severity maxSeverity = Severity.DEBUG;

    @Override
    public void log(LogRecord logRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Severity getMaxSeverity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
