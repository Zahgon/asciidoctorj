package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.Row;
import org.asciidoctor.ast.Table;
import org.asciidoctor.jruby.internal.RubyBlockListDecorator;
import org.asciidoctor.jruby.internal.RubyObjectWrapper;
import org.jruby.RubyArray;
import org.jruby.RubyNil;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.AbstractList;
import java.util.Collection;
import java.util.List;

public class TableImpl extends StructuralNodeImpl implements Table {

    private static final String FRAME_ATTR = "frame";

    private static final String GRID_ATTR = "grid";

    private Rows rows;

    public TableImpl(IRubyObject rubyObject) {
        super(rubyObject);
        rows = new Rows(getRubyProperty("rows"));
    }

    @Override
    public boolean hasHeaderOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFrame() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFrame(String frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getGrid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setGrid(String grid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Column> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Row> getFooter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Row> getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Row> getHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void assignColumnWidths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class Rows extends RubyObjectWrapper {

        public Rows(IRubyObject rubyNode) {
            super(rubyNode);
        }

        private RowList getHeader() {
            RubyArray headerRows = (RubyArray) getRubyProperty("head");
            return new RowList(headerRows);
        }

        private RowList getBody() {
            RubyArray bodyRows = (RubyArray) getRubyProperty("body");
            return new RowList(bodyRows);
        }

        private RowList getFooter() {
            RubyArray footerRows = (RubyArray) getRubyProperty("foot");
            return new RowList(footerRows);
        }

        private void setFooterRow(Row row) {
            RubyArray newFooterRows = getRuntime().newArray((IRubyObject) ((RowImpl) row).getRubyCells());
            getRubyObject().getInstanceVariables().setInstanceVariable("@foot", newFooterRows);
        }
    }

    class RowList extends AbstractList<Row> {

        private final RubyArray rubyArray;

        private RowList(RubyArray rubyArray) {
            this.rubyArray = rubyArray;
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean contains(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean add(Row row) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean retainAll(Collection<?> c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Row get(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Row set(int index, Row element) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void add(int index, Row element) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Row remove(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int indexOf(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int lastIndexOf(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
