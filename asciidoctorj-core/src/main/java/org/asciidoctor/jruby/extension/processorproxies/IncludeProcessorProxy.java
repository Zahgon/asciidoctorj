package org.asciidoctor.jruby.extension.processorproxies;

import org.asciidoctor.ast.Document;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.asciidoctor.extension.IncludeProcessor;
import org.asciidoctor.extension.PreprocessorReader;
import org.asciidoctor.jruby.extension.internal.PreprocessorReaderImpl;
import org.asciidoctor.jruby.internal.*;
import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyHash;
import org.jruby.anno.JRubyMethod;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.Block;
import org.jruby.runtime.Helpers;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class IncludeProcessorProxy extends AbstractProcessorProxy<IncludeProcessor> {

    public IncludeProcessorProxy(JRubyAsciidoctor asciidoctor, RubyClass metaClass, Class<? extends IncludeProcessor> includeProcessorClass) {
        super(asciidoctor, metaClass, includeProcessorClass);
    }

    public IncludeProcessorProxy(JRubyAsciidoctor asciidoctor, RubyClass metaClass, IncludeProcessor includeProcessor) {
        super(asciidoctor, metaClass, includeProcessor);
    }

    public static RubyClass register(final JRubyAsciidoctor asciidoctor, final Class<? extends IncludeProcessor> includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RubyClass register(final JRubyAsciidoctor asciidoctor, final IncludeProcessor includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "initialize", required = 1)
    public IRubyObject initialize(ThreadContext context, IRubyObject options) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "handles?", required = 1)
    public IRubyObject handles(ThreadContext context, IRubyObject target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "process", required = 4)
    public IRubyObject process(ThreadContext context, IRubyObject[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
