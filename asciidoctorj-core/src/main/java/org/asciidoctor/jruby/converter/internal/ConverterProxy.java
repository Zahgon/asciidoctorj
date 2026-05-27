package org.asciidoctor.jruby.converter.internal;

import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.converter.Converter;
import org.asciidoctor.converter.ConverterFor;
import org.asciidoctor.converter.OutputFormatWriter;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.asciidoctor.jruby.internal.JRubyAsciidoctor;
import org.asciidoctor.jruby.internal.RubyHashMapDecorator;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.asciidoctor.jruby.internal.RubyOutputStreamWrapper;
import org.asciidoctor.log.Logging;
import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyHash;
import org.jruby.RubyModule;
import org.jruby.RubyObject;
import org.jruby.RubyString;
import org.jruby.anno.JRubyMethod;
import org.jruby.java.proxies.JavaProxy;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.Block;
import org.jruby.runtime.Helpers;
import org.jruby.runtime.ObjectAllocator;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Map;

public class ConverterProxy<T> extends RubyObject {

    protected static final String METHOD_NAME_INITIALIZE = "initialize";

    private final JRubyAsciidoctor asciidoctor;

    private T output;

    public static <U, T extends Converter<U> & OutputFormatWriter<U>> RubyClass register(JRubyAsciidoctor asciidoctor, final Class<T> converterClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Allocator implements ObjectAllocator {

        private final Class<? extends Converter> converterClass;

        private final JRubyAsciidoctor asciidoctor;

        public Allocator(Class<? extends Converter> converterClass, JRubyAsciidoctor asciidoctor) {
            this.converterClass = converterClass;
            this.asciidoctor = asciidoctor;
        }

        @Override
        public IRubyObject allocate(Ruby runtime, RubyClass rubyClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Class<? extends Converter> getConverterClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final Class<? extends Converter> converterClass;

    private Converter<T> delegate;

    public ConverterProxy(Ruby runtime, RubyClass metaClass, Class<? extends Converter> converterClass, JRubyAsciidoctor asciidoctor) {
        super(runtime, metaClass);
        this.converterClass = converterClass;
        this.asciidoctor = asciidoctor;
    }

    @JRubyMethod(required = 1, optional = 1)
    public IRubyObject initialize(ThreadContext context, IRubyObject[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getOutfileSuffix() {
        String outfileSuffix = this.delegate.getOutfileSuffix();
        if (outfileSuffix == null && delegate.getClass().getAnnotation(ConverterFor.class) != null) {
            ConverterFor converterAnnotation = delegate.getClass().getAnnotation(ConverterFor.class);
            if (converterAnnotation.suffix() != ConverterFor.UNDEFINED) {
                outfileSuffix = converterAnnotation.suffix();
                this.delegate.setOutfileSuffix(outfileSuffix);
            }
        }
        return outfileSuffix;
    }

    @JRubyMethod(required = 1, optional = 2)
    public IRubyObject convert(ThreadContext context, IRubyObject[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JRubyMethod
    public IRubyObject write(ThreadContext context, IRubyObject output, IRubyObject target) throws IOException {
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

    private static String getModuleName(Class<?> converterClass) {
        StringBuilder sb = new StringBuilder();
        for (String s : converterClass.getPackage().getName().split("\\.")) {
            sb.append(s.substring(0, 1).toUpperCase()).append(s.substring(1).toLowerCase());
        }
        return sb.toString();
    }
}
