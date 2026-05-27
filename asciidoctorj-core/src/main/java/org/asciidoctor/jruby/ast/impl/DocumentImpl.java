package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.*;
import org.asciidoctor.jruby.internal.RubyHashMapDecorator;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.jruby.*;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DocumentImpl extends StructuralNodeImpl implements Document {

    public DocumentImpl(IRubyObject document) {
        super(document);
    }

    @Override
    public String getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getSourceLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBasebackend(String backend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<Object, Object> getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Title getStructuredDoctitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDoctitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Author> getAuthors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getAndIncrementCounter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getAndIncrementCounter(String name, int initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSourcemap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSourcemap(boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Catalog getCatalog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RevisionInfo getRevisionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
