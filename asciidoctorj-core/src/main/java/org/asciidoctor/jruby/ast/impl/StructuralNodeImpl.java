package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Cursor;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.jruby.internal.RubyBlockListDecorator;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.asciidoctor.jruby.internal.RubyUtils;
import org.jruby.RubyArray;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.List;
import java.util.Map;

public class StructuralNodeImpl extends ContentNodeImpl implements StructuralNode {

    public StructuralNodeImpl(IRubyObject blockDelegate) {
        super(blockDelegate);
    }

    @Override
    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCaption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCaption(String caption) {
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
    public List<StructuralNode> getBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void append(StructuralNode block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String convert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLevel(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cursor getSourceLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContentModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getSubstitutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSubstitutionEnabled(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeSubstitution(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addSubstitution(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prependSubstitution(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSubstitutions(String... substitutions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StructuralNode> findBy(Map<Object, Object> selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
