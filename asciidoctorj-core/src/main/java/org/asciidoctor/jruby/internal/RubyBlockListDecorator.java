package org.asciidoctor.jruby.internal;

import org.asciidoctor.jruby.ast.impl.ContentNodeImpl;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.jruby.RubyArray;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;

public class RubyBlockListDecorator<T> extends AbstractList<T> {

    private final RubyArray rubyBlockList;

    public RubyBlockListDecorator(RubyArray rubyBlockList) {
        this.rubyBlockList = rubyBlockList;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(T abstractBlock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Collection<Object> getDelegateCollection(Collection<?> c) {
        Collection<Object> delegateList = new ArrayList<Object>(c.size());
        for (Object o : c) {
            if (o instanceof ContentNodeImpl) {
                delegateList.add(((ContentNodeImpl) o).getRubyObject());
            } else {
                delegateList.add(o);
            }
        }
        return delegateList;
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T set(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int index, T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T remove(int index) {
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
