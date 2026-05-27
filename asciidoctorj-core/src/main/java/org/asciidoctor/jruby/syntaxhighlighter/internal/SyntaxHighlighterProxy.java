package org.asciidoctor.jruby.syntaxhighlighter.internal;

import org.asciidoctor.ast.Block;
import org.asciidoctor.ast.Document;
import org.asciidoctor.extension.LocationType;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.asciidoctor.jruby.internal.Extensions;
import org.asciidoctor.jruby.internal.JRubyAsciidoctor;
import org.asciidoctor.jruby.internal.RubyHashMapDecorator;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.asciidoctor.log.Logging;
import org.asciidoctor.syntaxhighlighter.HighlightResult;
import org.asciidoctor.syntaxhighlighter.Highlighter;
import org.asciidoctor.syntaxhighlighter.Formatter;
import org.asciidoctor.syntaxhighlighter.SyntaxHighlighterAdapter;
import org.asciidoctor.syntaxhighlighter.StylesheetWriter;
import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyHash;
import org.jruby.RubyModule;
import org.jruby.RubyObject;
import org.jruby.RubyString;
import org.jruby.anno.JRubyMethod;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.Helpers;
import org.jruby.runtime.ObjectAllocator;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

public class SyntaxHighlighterProxy extends RubyObject {

    protected static final String METHOD_NAME_INITIALIZE = "initialize";

    private final Class<? extends SyntaxHighlighterAdapter> highlighterClass;

    private final JRubyAsciidoctor asciidoctor;

    public static <T extends SyntaxHighlighterAdapter> RubyClass register(JRubyAsciidoctor asciidoctor, final Class<T> highlighterClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SyntaxHighlighterAdapter delegate;

    public static class Allocator implements ObjectAllocator {

        private final Class<? extends SyntaxHighlighterAdapter> syntaxHighlighterClass;

        private final JRubyAsciidoctor asciidoctor;

        public Allocator(Class<? extends SyntaxHighlighterAdapter> syntaxHighlighterClass, JRubyAsciidoctor asciidoctor) {
            this.syntaxHighlighterClass = syntaxHighlighterClass;
            this.asciidoctor = asciidoctor;
        }

        @Override
        public IRubyObject allocate(Ruby runtime, RubyClass rubyClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Class<? extends SyntaxHighlighterAdapter> getSyntaxHighlighterClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SyntaxHighlighterProxy(Ruby runtime, RubyClass metaClass, Class<? extends SyntaxHighlighterAdapter> highlighterClass, JRubyAsciidoctor asciidoctor) {
        super(runtime, metaClass);
        this.highlighterClass = highlighterClass;
        this.asciidoctor = asciidoctor;
    }

    @JRubyMethod(required = 1, optional = 2)
    public IRubyObject initialize(ThreadContext context, IRubyObject[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "docinfo?", required = 1)
    public IRubyObject hasDocInfo(ThreadContext context, IRubyObject location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "docinfo", required = 3)
    public IRubyObject getDocInfo(ThreadContext context, IRubyObject location, IRubyObject document, IRubyObject opts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "write_stylesheet?", required = 1)
    public IRubyObject isWriteStylesheet(ThreadContext context, IRubyObject document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "write_stylesheet", required = 2)
    public IRubyObject writeStylesheet(ThreadContext context, IRubyObject document, IRubyObject to_dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "highlight?")
    public IRubyObject isHighlight(ThreadContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "highlight", required = 4)
    public IRubyObject highlight(ThreadContext context, IRubyObject[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "format", required = 3)
    public IRubyObject format(ThreadContext context, IRubyObject blockRuby, IRubyObject langRuby, IRubyObject optionsRuby) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void includeModule(RubyClass clazz, String moduleName, String... moduleNames) {
        RubyModule module = clazz.getRuntime().getModule(moduleName);
        if (moduleNames != null && moduleNames.length > 0) {
            for (String submoduleName : moduleNames) {
                module = module.getModule(submoduleName);
            }
        }
        clazz.includeModule(module);
    }

    private static String getModuleName(Class<?> highlighterClass) {
        StringBuilder sb = new StringBuilder();
        for (String s : highlighterClass.getPackage().getName().split("\\.")) {
            sb.append(s.substring(0, 1).toUpperCase()).append(s.substring(1).toLowerCase());
        }
        return sb.toString();
    }
}
