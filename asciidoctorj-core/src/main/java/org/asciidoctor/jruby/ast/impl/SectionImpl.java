package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Section;
import org.jruby.runtime.builtin.IRubyObject;

public class SectionImpl extends StructuralNodeImpl implements Section {

    public SectionImpl(IRubyObject blockDelegate) {
        super(blockDelegate);
    }

    @Override
    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNumeral() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSectionName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSpecial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNumbered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSectnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSectnum(String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
