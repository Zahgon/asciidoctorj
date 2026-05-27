package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.List;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.jruby.internal.RubyBlockListDecorator;
import org.jruby.RubyArray;
import org.jruby.runtime.builtin.IRubyObject;

public class ListImpl extends StructuralNodeImpl implements List {

    public ListImpl(IRubyObject delegate) {
        super(delegate);
    }

    @Override
    public java.util.List<StructuralNode> getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String convert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public java.util.List<StructuralNode> getBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
