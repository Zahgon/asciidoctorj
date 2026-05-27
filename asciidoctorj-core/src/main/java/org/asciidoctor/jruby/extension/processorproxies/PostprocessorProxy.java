package org.asciidoctor.jruby.extension.processorproxies;

import org.asciidoctor.ast.Document;
import org.asciidoctor.extension.Postprocessor;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.asciidoctor.jruby.internal.JRubyAsciidoctor;
import org.asciidoctor.jruby.internal.RubyHashMapDecorator;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.asciidoctor.jruby.internal.RubyUtils;
import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyHash;
import org.jruby.anno.JRubyMethod;
import org.jruby.runtime.Block;
import org.jruby.runtime.Helpers;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

public class PostprocessorProxy extends AbstractProcessorProxy<Postprocessor> {

    public PostprocessorProxy(JRubyAsciidoctor asciidoctor, RubyClass metaClass, Class<? extends Postprocessor> postprocessorClass) {
        super(asciidoctor, metaClass, postprocessorClass);
    }

    public PostprocessorProxy(JRubyAsciidoctor asciidoctor, RubyClass metaClass, Postprocessor postprocessor) {
        super(asciidoctor, metaClass, postprocessor);
    }

    public static RubyClass register(final JRubyAsciidoctor asciidoctor, final Class<? extends Postprocessor> postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RubyClass register(final JRubyAsciidoctor asciidoctor, final Postprocessor postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "initialize", required = 1)
    public IRubyObject initialize(ThreadContext context, IRubyObject options) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod(name = "process", required = 2)
    public IRubyObject process(ThreadContext context, IRubyObject document, IRubyObject output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
