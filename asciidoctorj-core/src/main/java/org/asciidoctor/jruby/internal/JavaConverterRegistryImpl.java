package org.asciidoctor.jruby.internal;

import org.asciidoctor.converter.Converter;
import org.asciidoctor.converter.ConverterFor;
import org.asciidoctor.converter.JavaConverterRegistry;
import org.asciidoctor.converter.OutputFormatWriter;
import org.asciidoctor.jruby.converter.internal.ConverterProxy;
import org.jruby.Ruby;
import org.jruby.RubyArray;
import org.jruby.RubyClass;
import org.jruby.RubyModule;
import java.util.HashMap;
import java.util.Map;

public class JavaConverterRegistryImpl implements JavaConverterRegistry {

    private Ruby rubyRuntime;

    private JRubyAsciidoctor asciidoctor;

    public JavaConverterRegistryImpl(JRubyAsciidoctor asciidoctor) {
        this.asciidoctor = asciidoctor;
        this.rubyRuntime = asciidoctor.getRubyRuntime();
    }

    @Override
    public <U, T extends Converter<U> & OutputFormatWriter<U>> void register(final Class<T> converterClass, String... backends) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> resolve(String backend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RubyModule getConverterFactory() {
        return rubyRuntime.getModule("Asciidoctor").getModule("Converter");
    }

    @Override
    public Map<String, Class<?>> converters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
