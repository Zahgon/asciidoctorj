package org.asciidoctor.jruby.internal;

import org.asciidoctor.extension.BlockMacroProcessor;
import org.asciidoctor.extension.BlockProcessor;
import org.asciidoctor.extension.DocinfoProcessor;
import org.asciidoctor.extension.ExtensionGroup;
import org.asciidoctor.extension.IncludeProcessor;
import org.asciidoctor.extension.InlineMacroProcessor;
import org.asciidoctor.extension.Postprocessor;
import org.asciidoctor.extension.Preprocessor;
import org.asciidoctor.extension.Treeprocessor;
import org.asciidoctor.jruby.extension.processorproxies.AbstractProcessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.BlockMacroProcessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.BlockProcessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.DocinfoProcessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.IncludeProcessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.InlineMacroProcessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.PostprocessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.PreprocessorProxy;
import org.asciidoctor.jruby.extension.processorproxies.TreeprocessorProxy;
import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyModule;
import org.jruby.RubyObject;
import org.jruby.anno.JRubyMethod;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.Block;
import org.jruby.runtime.ObjectAllocator;
import org.jruby.runtime.ThreadContext;
import org.jruby.runtime.builtin.IRubyObject;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by robertpanzer on 21.07.17.
 */
public class ExtensionGroupImpl implements ExtensionGroup {

    private JRubyAsciidoctor asciidoctor;

    private final Ruby rubyRuntime;

    private final String groupName;

    private final RubyModule asciidoctorModule;

    private final RubyClass extensionGroupClass;

    private List<Registrator> registrators = new ArrayList<>();

    public ExtensionGroupImpl(String groupName, JRubyAsciidoctor asciidoctor, RubyClass extensionGroupClass) {
        this.groupName = groupName;
        this.asciidoctor = asciidoctor;
        this.rubyRuntime = asciidoctor.getRubyRuntime();
        this.asciidoctorModule = rubyRuntime.getModule("AsciidoctorModule");
        this.extensionGroupClass = extensionGroupClass;
    }

    public String getGroupName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RubyClass createExtensionGroupClass(final Ruby rubyRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ExtensionGroupRegistrationCallback extends RubyObject {

        private List<Registrator> registrators = new ArrayList<>();

        ExtensionGroupRegistrationCallback(Ruby runtime, RubyClass metaClass) {
            super(runtime, metaClass);
        }

        @JRubyMethod(name = "register_extensions", required = 2)
        public IRubyObject registerExtensions(ThreadContext context, IRubyObject registry, IRubyObject rubyRegistrators) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public void unregister() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup docinfoProcessor(final Class<? extends DocinfoProcessor> docInfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup docinfoProcessor(final DocinfoProcessor docInfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup docinfoProcessor(final String docInfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup preprocessor(final Class<? extends Preprocessor> preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup preprocessor(final Preprocessor preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup preprocessor(final String preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup postprocessor(final String postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup postprocessor(final Class<? extends Postprocessor> postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup postprocessor(final Postprocessor postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup includeProcessor(final String includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup includeProcessor(final Class<? extends IncludeProcessor> includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup includeProcessor(final IncludeProcessor includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup treeprocessor(final Treeprocessor treeprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup treeprocessor(final Class<? extends Treeprocessor> treeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup treeprocessor(final String treeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup block(final String blockName, final String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup block(final String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup block(final String blockName, final Class<? extends BlockProcessor> blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup block(final Class<? extends BlockProcessor> blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup block(final BlockProcessor blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup block(final String blockName, final BlockProcessor blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup blockMacro(final String blockName, final Class<? extends BlockMacroProcessor> blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup blockMacro(final Class<? extends BlockMacroProcessor> blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup blockMacro(final String blockName, final String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup blockMacro(final String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup blockMacro(final BlockMacroProcessor blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup inlineMacro(final InlineMacroProcessor inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup inlineMacro(final String name, final Class<? extends InlineMacroProcessor> inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup inlineMacro(final Class<? extends InlineMacroProcessor> inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup inlineMacro(final String name, final String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup inlineMacro(final String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup requireRubyLibrary(final String requiredLibrary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup loadRubyClass(final InputStream rubyClassStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyPreprocessor(final String preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyPostprocessor(final String postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyDocinfoProcessor(final String docinfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyIncludeProcessor(final String includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyTreeprocessor(final String treeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyBlock(final String blockName, final String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyBlock(final String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyBlockMacro(final String blockName, final String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyBlockMacro(final String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyInlineMacro(final String macroName, final String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup rubyInlineMacro(final String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface Registrator {

        void register(IRubyObject registry);
    }
}
