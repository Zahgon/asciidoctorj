package org.asciidoctor.jruby.extension.internal;

import org.asciidoctor.extension.Reader;
import org.asciidoctor.jruby.internal.RubyObjectWrapper;
import org.jruby.Ruby;
import org.jruby.RubyArray;
import org.jruby.RubyClass;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.List;

public class ReaderImpl extends RubyObjectWrapper implements Reader {

    public ReaderImpl(IRubyObject rubyNode) {
        super(rubyNode);
    }

    static ReaderImpl createReader(Ruby runtime, List<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLineNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasMoreLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNextLineEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String read() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> readLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getSourceLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void restoreLine(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void restoreLines(List<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String peekLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> peekLines(int lineCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean advance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void terminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
