package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Catalog;
import org.asciidoctor.ast.Footnote;
import org.asciidoctor.ast.ImageReference;
import org.asciidoctor.ast.Link;
import org.asciidoctor.jruby.internal.RubyHashMapDecorator;
import org.jruby.RubyArray;
import org.jruby.RubyHash;
import org.jruby.RubyStruct;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CatalogImpl implements Catalog {

    private final Map<String, Object> catalog;

    public CatalogImpl(Map<String, Object> catalog) {
        this.catalog = catalog;
    }

    @Override
    public List<Footnote> getFootnotes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ImageReference> getImages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Link> getLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getRefs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
