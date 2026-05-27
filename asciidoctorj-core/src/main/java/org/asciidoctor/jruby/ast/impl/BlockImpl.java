package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Block;
import org.jruby.RubyArray;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.Arrays;
import java.util.List;

public class BlockImpl extends StructuralNodeImpl implements Block {

    public BlockImpl(IRubyObject blockDelegate) {
        super(blockDelegate);
    }

    @Override
    public List<String> getLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLines(List<String> lines) {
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
}
