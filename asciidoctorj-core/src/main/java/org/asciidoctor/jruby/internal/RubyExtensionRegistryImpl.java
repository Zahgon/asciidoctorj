package org.asciidoctor.jruby.internal;

import org.asciidoctor.extension.RubyExtensionRegistry;
import org.jruby.Ruby;
import org.jruby.RubyModule;
import java.io.InputStream;

public class RubyExtensionRegistryImpl implements RubyExtensionRegistry {

    private Ruby rubyRuntime;

    public RubyExtensionRegistryImpl(final Ruby rubyRuntime) {
        this.rubyRuntime = rubyRuntime;
    }

    @Override
    public RubyExtensionRegistryImpl requireLibrary(String requiredLibrary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl loadClass(InputStream rubyClassStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl preprocessor(String preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl postprocessor(String postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl docinfoProcessor(String docinfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl includeProcessor(String includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl treeprocessor(String treeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl block(String blockName, String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl block(String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl blockMacro(String blockName, String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl blockMacro(String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl inlineMacro(String blockName, String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RubyExtensionRegistryImpl inlineMacro(String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RubyModule getAsciidoctorModule() {
        return rubyRuntime.getModule("AsciidoctorModule");
    }
}
