package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.PhraseNode;
import org.jruby.runtime.builtin.IRubyObject;

public class PhraseNodeImpl extends ContentNodeImpl implements PhraseNode {

    public PhraseNodeImpl(IRubyObject delegate) {
        super(delegate);
    }

    @Override
    public String convert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
