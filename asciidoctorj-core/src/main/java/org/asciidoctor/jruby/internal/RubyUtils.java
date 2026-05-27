package org.asciidoctor.jruby.internal;

import org.jruby.Ruby;
import org.jruby.RubySymbol;
import org.jruby.runtime.builtin.IRubyObject;
import java.io.InputStream;

public class RubyUtils {

    public static <T> T rubyToJava(Ruby runtime, IRubyObject rubyObject, Class<T> returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RubySymbol toSymbol(Ruby rubyRuntime, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void requireLibrary(Ruby rubyRuntime, String require) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void loadRubyClass(Ruby rubyRuntime, InputStream rubyClassDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setGlobalVariable(Ruby rubyRuntime, String variableName, Object variableValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
