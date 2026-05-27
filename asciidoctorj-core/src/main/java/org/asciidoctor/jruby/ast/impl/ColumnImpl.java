package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.Table;
import org.jruby.runtime.builtin.IRubyObject;

public class ColumnImpl extends ContentNodeImpl implements Column {

    public ColumnImpl(IRubyObject rubyNode) {
        super(rubyNode);
    }

    @Override
    public String getStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setStyle(String style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table getTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColumnNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWidth(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table.HorizontalAlignment getHorizontalAlignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHorizontalAlignment(Table.HorizontalAlignment halign) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table.VerticalAlignment getVerticalAlignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVerticalAlignment(Table.VerticalAlignment valign) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
