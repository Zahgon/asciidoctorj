package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Footnote;
import org.jruby.RubyStruct;
import org.jruby.javasupport.JavaEmbedUtils;

public class FootnoteImpl implements Footnote {

    private static final String INDEX_KEY_NAME = "index";

    private static final String ID_KEY_NAME = "id";

    private static final String TEXT_KEY_NAME = "text";

    private Long index;

    private String id;

    private String text;

    private static Object aref(RubyStruct s, String key) {
        return JavaEmbedUtils.rubyToJava(s.aref(s.getRuntime().newString(key)));
    }

    public static Footnote getInstance(Long index, String id, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Footnote getInstance(RubyStruct rubyFootnote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
