package org.asciidoctor.jruby.internal;

import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyKernel;
import org.jruby.RubyModule;
import org.jruby.RubyNumeric;
import org.jruby.RubyObject;
import org.jruby.RubyString;
import org.jruby.anno.JRubyMethod;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.io.IOException;
import java.io.OutputStream;

public class RubyOutputStreamWrapper extends RubyObject {

    public static final String RUBY_CLASS_NAME = "OutputStreamWrapper";

    private OutputStream out;

    private int bytesWritten = 0;

    static IRubyObject wrap(final Ruby rubyRuntime, final OutputStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RubyOutputStreamWrapper(final Ruby rubyRuntime, final RubyClass rubyClass) {
        super(rubyRuntime, rubyClass);
    }

    public void setOut(OutputStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OutputStream getOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void createOutputStreamWrapperClass(final Ruby rubyRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static RubyClass getOutputStreamWrapperClass(final Ruby rubyRuntime) {
        RubyModule asciidoctorModule = rubyRuntime.getModule("AsciidoctorJ");
        return asciidoctorModule.getClass(RUBY_CLASS_NAME);
    }

    @JRubyMethod(name = "write", required = 1)
    public IRubyObject write(ThreadContext context, IRubyObject arg) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "<<", required = 1)
    public IRubyObject append(ThreadContext context, IRubyObject arg) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "printf", required = 1, rest = true)
    public IRubyObject printf(ThreadContext context, IRubyObject[] args) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "size")
    public IRubyObject size(ThreadContext context) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeToStream(IRubyObject arg) throws IOException {
        final byte[] bytes = convertToBytes(arg);
        out.write(bytes);
        bytesWritten += bytes.length;
    }

    private byte[] convertToBytes(IRubyObject arg) {
        if (arg instanceof RubyString) {
            return ((RubyString) arg).getBytes();
        } else if (arg instanceof RubyNumeric) {
            return arg.asString().getBytes();
        } else {
            throw new IllegalArgumentException("Don't know how to write a " + arg + " " + arg.getClass());
        }
    }
}
