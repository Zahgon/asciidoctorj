package org.asciidoctor.jruby.internal;

import org.asciidoctor.extension.BlockMacroProcessor;
import org.asciidoctor.extension.BlockProcessor;
import org.asciidoctor.extension.DocinfoProcessor;
import org.asciidoctor.extension.IncludeProcessor;
import org.asciidoctor.extension.InlineMacroProcessor;
import org.asciidoctor.extension.JavaExtensionRegistry;
import org.asciidoctor.extension.Name;
import org.asciidoctor.extension.Postprocessor;
import org.asciidoctor.extension.Preprocessor;
import org.asciidoctor.extension.Treeprocessor;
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
import java.lang.annotation.Annotation;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaExtensionRegistryImpl implements JavaExtensionRegistry {

    private final JRubyAsciidoctor asciidoctor;

    private Ruby rubyRuntime;

    public JavaExtensionRegistryImpl(final JRubyAsciidoctor asciidoctor) {
        this.rubyRuntime = asciidoctor.getRubyRuntime();
        this.asciidoctor = asciidoctor;
    }

    @Override
    public JavaExtensionRegistry docinfoProcessor(Class<? extends DocinfoProcessor> docInfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry docinfoProcessor(DocinfoProcessor docInfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry docinfoProcessor(String docInfoProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry preprocessor(Class<? extends Preprocessor> preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry preprocessor(Preprocessor preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry preprocessor(String preprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry postprocessor(String postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry postprocessor(Class<? extends Postprocessor> postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry postprocessor(Postprocessor postprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry includeProcessor(String includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry includeProcessor(Class<? extends IncludeProcessor> includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry includeProcessor(IncludeProcessor includeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry treeprocessor(Treeprocessor treeprocessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry treeprocessor(Class<? extends Treeprocessor> abstractTreeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry treeprocessor(String treeProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry block(String blockName, String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry block(String blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry block(String blockName, Class<? extends BlockProcessor> blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry block(Class<? extends BlockProcessor> blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry block(BlockProcessor blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry block(String blockName, BlockProcessor blockProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry blockMacro(String blockName, Class<? extends BlockMacroProcessor> blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry blockMacro(Class<? extends BlockMacroProcessor> blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry blockMacro(String blockName, String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry blockMacro(String blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry blockMacro(BlockMacroProcessor blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry blockMacro(String macroName, BlockMacroProcessor blockMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry inlineMacro(String macroName, InlineMacroProcessor inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry inlineMacro(InlineMacroProcessor inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry inlineMacro(String macroName, Class<? extends InlineMacroProcessor> inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry inlineMacro(Class<? extends InlineMacroProcessor> inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry inlineMacro(String macroName, String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry inlineMacro(String inlineMacroProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<Name> getNameAnnotations(Annotation[] annotations, Set<Annotation> visitedAnnotations) {
        Set<Name> allNameAnnotations = new HashSet<>();
        for (Annotation anno : annotations) {
            if (visitedAnnotations.contains(anno)) {
                continue;
            }
            if (anno.annotationType().isAssignableFrom(Name.class)) {
                allNameAnnotations.add((Name) anno);
            } else {
                visitedAnnotations.add(anno);
                allNameAnnotations.addAll(getNameAnnotations(anno.annotationType().getAnnotations(), visitedAnnotations));
            }
        }
        return allNameAnnotations;
    }

    private Set<String> getNames(Class<?> clazz) {
        Set<String> nameAnnotations = getNameAnnotations(clazz.getAnnotations(), new HashSet<Annotation>()).stream().map(Name::value).distinct().collect(Collectors.toSet());
        if (nameAnnotations.isEmpty()) {
            throw new IllegalArgumentException(clazz + " must be registered with a name or it must have a Name annotation!");
        } else {
            return nameAnnotations;
        }
    }

    private RubyModule getAsciidoctorModule() {
        return rubyRuntime.getModule("AsciidoctorModule");
    }
}
