package org.asciidoctor.jruby.internal;

import org.jruby.Ruby;
import org.jruby.RubyArray;
import org.jruby.RubyFixnum;
import org.jruby.RubyNil;
import org.jruby.RubyNumeric;
import org.jruby.RubySymbol;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.ArrayList;
import java.util.List;

public class RubyObjectWrapper {

    protected Ruby runtime;

    protected IRubyObject rubyNode;

    public RubyObjectWrapper(IRubyObject rubyNode) {
        this.rubyNode = rubyNode;
        this.runtime = rubyNode.getRuntime();
    }

    public IRubyObject getRubyObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Ruby getRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getString(String propertyName, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setString(String propertyName, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSymbol(String propertyName, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSymbol(String propertyName, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBoolean(String propertyName, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBoolean(String propertyName, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInt(String propertyName, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInt(String propertyName, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> getList(String propertyName, Class<T> elementClass, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IRubyObject getRubyProperty(String propertyName, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRubyProperty(String propertyName, IRubyObject arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getProperty(String propertyName, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object toJava(IRubyObject rubyObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T toJava(IRubyObject rubyObject, Class<T> targetClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
