package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.ListItem;
import org.jruby.runtime.builtin.IRubyObject;

public class ListItemImpl extends StructuralNodeImpl implements ListItem {

    public ListItemImpl(IRubyObject listDelegate) {
        super(listDelegate);
    }

    @Override
    public String getMarker() {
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
    public boolean hasText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
