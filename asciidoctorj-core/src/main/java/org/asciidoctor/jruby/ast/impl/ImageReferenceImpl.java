package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.ImageReference;
import org.jruby.RubyStruct;
import org.jruby.javasupport.JavaEmbedUtils;

public class ImageReferenceImpl implements ImageReference {

    private static final String IMAGESDIR_KEY_NAME = "imagesdir";

    private static final String TARGET_KEY_NAME = "target";

    private final String target;

    private final String imagesdir;

    private ImageReferenceImpl(String target, String imagesdir) {
        this.target = target;
        this.imagesdir = imagesdir;
    }

    static ImageReference getInstance(RubyStruct rubyStruct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Object aref(RubyStruct s, String key) {
        return JavaEmbedUtils.rubyToJava(s.aref(s.getRuntime().newString(key)));
    }

    @Override
    public String getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getImagesdir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
