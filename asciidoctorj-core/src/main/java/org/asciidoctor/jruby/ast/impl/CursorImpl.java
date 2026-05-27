package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Cursor;
import org.asciidoctor.jruby.internal.RubyObjectWrapper;
import org.jruby.runtime.builtin.IRubyObject;

public class CursorImpl extends RubyObjectWrapper implements Cursor {

    public CursorImpl(IRubyObject rubyNode) {
        super(rubyNode);
    }

    @Override
    public int getLineNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
