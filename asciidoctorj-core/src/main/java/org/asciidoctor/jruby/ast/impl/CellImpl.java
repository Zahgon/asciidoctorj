package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Cell;
import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.Table;
import org.jruby.runtime.builtin.IRubyObject;

public class CellImpl extends StructuralNodeImpl implements Cell {

    public CellImpl(IRubyObject rubyNode) {
        super(rubyNode);
    }

    @Override
    public Column getColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColspan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRowspan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSource(String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    @Override
    public Document getInnerDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInnerDocument(Document document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
