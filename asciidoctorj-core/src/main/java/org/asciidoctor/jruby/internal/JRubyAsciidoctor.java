package org.asciidoctor.jruby.internal;

import org.asciidoctor.Attributes;
import org.asciidoctor.Options;
import org.asciidoctor.ast.Document;
import org.asciidoctor.converter.JavaConverterRegistry;
import org.asciidoctor.extension.ExtensionGroup;
import org.asciidoctor.extension.JavaExtensionRegistry;
import org.asciidoctor.extension.RubyExtensionRegistry;
import org.asciidoctor.jruby.AsciidoctorJRuby;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.asciidoctor.jruby.converter.internal.ConverterRegistryExecutor;
import org.asciidoctor.jruby.extension.internal.ExtensionRegistryExecutor;
import org.asciidoctor.jruby.log.internal.JULLogHandler;
import org.asciidoctor.jruby.log.internal.JavaLogger;
import org.asciidoctor.jruby.log.internal.LogHandlerRegistryExecutor;
import org.asciidoctor.jruby.syntaxhighlighter.internal.SyntaxHighlighterRegistryExecutor;
import org.asciidoctor.log.LogHandler;
import org.asciidoctor.log.LogRecord;
import org.asciidoctor.syntaxhighlighter.SyntaxHighlighterRegistry;
import org.jruby.*;
import org.jruby.exceptions.RaiseException;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.builtin.IRubyObject;
import java.io.*;
import java.util.*;
import java.util.logging.Logger;

public class JRubyAsciidoctor implements AsciidoctorJRuby, LogHandler {

    private static final Logger logger = Logger.getLogger(JRubyAsciidoctor.class.getName());

    private static final String GEM_PATH = "GEM_PATH";

    protected RubyGemsPreloader rubyGemsPreloader;

    protected Ruby rubyRuntime;

    private RubyClass extensionGroupClass;

    private final List<LogHandler> logHandlers = new ArrayList<>();

    public JRubyAsciidoctor() {
        this(createRubyRuntime(Collections.singletonMap(GEM_PATH, null), new ArrayList<>(), null));
        processRegistrations(this);
    }

    private JRubyAsciidoctor(final Ruby rubyRuntime) {
        this.rubyRuntime = rubyRuntime;
        InputStream inputStream = getClass().getResourceAsStream("asciidoctorclass.rb");
        final String script = IOUtils.readFull(inputStream);
        this.rubyRuntime.evalScriptlet(script);
        this.rubyGemsPreloader = new RubyGemsPreloader(this.rubyRuntime);
        this.logHandlers.add(new JULLogHandler());
        RubyOutputStreamWrapper.createOutputStreamWrapperClass(this.rubyRuntime);
    }

    public static JRubyAsciidoctor create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JRubyAsciidoctor create(String gemPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JRubyAsciidoctor create(List<String> loadPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JRubyAsciidoctor create(ClassLoader classloader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JRubyAsciidoctor create(ClassLoader classloader, String gemPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JRubyAsciidoctor create(List<String> loadPaths, String gemPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JRubyAsciidoctor processRegistrations(JRubyAsciidoctor asciidoctor) {
        registerExtensions(asciidoctor);
        registerConverters(asciidoctor);
        registerSyntaxHighlighters(asciidoctor);
        registerLogHandlers(asciidoctor);
        JavaLogger.install(asciidoctor.getRubyRuntime(), asciidoctor);
        return asciidoctor;
    }

    private static void registerConverters(AsciidoctorJRuby asciidoctor) {
        new ConverterRegistryExecutor(asciidoctor).registerAllConverters();
    }

    private static void registerExtensions(AsciidoctorJRuby asciidoctor) {
        new ExtensionRegistryExecutor(asciidoctor).registerAllExtensions();
    }

    private static void registerSyntaxHighlighters(AsciidoctorJRuby asciidoctor) {
        new SyntaxHighlighterRegistryExecutor(asciidoctor).registerAllSyntaxHighlighter();
    }

    private static void registerLogHandlers(AsciidoctorJRuby asciidoctor) {
        new LogHandlerRegistryExecutor(asciidoctor).registerAllLogHandlers();
    }

    private static JRubyAsciidoctor createJRubyAsciidoctorInstance(Map<String, String> environmentVars, List<String> loadPaths, ClassLoader classloader) {
        Ruby rubyRuntime = createRubyRuntime(environmentVars, loadPaths, classloader);
        return new JRubyAsciidoctor(rubyRuntime);
    }

    private static Ruby createRubyRuntime(Map<String, String> environmentVars, List<String> loadPaths, ClassLoader classloader) {
        Map<String, String> env = environmentVars != null ? new HashMap<>(environmentVars) : new HashMap<>();
        RubyInstanceConfig config = createOptimizedConfiguration();
        if (classloader != null) {
            config.setLoader(classloader);
        }
        injectEnvironmentVariables(config, env);
        return JavaEmbedUtils.initialize(loadPaths, config);
    }

    private static void injectEnvironmentVariables(RubyInstanceConfig config, Map<String, String> environmentVars) {
        EnvironmentInjector environmentInjector = new EnvironmentInjector(config);
        environmentInjector.inject(environmentVars);
    }

    private static RubyInstanceConfig createOptimizedConfiguration() {
        return new RubyInstanceConfig();
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerLogHandler(final LogHandler logHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterLogHandler(final LogHandler logHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Ruby getRubyRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> convertAllFiles(Options options, final Iterable<File> asciidoctorFiles) {
        List<String> asciidoctorContent = new ArrayList<>();
        for (File asciidoctorFile : asciidoctorFiles) {
            String renderedFile = convertFile(asciidoctorFile, options);
            if (renderedFile != null) {
                asciidoctorContent.add(renderedFile);
            }
        }
        return asciidoctorContent;
    }

    @Override
    public void requireLibrary(String... library) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void requireLibraries(Collection<String> libraries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaExtensionRegistry javaExtensionRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RubyExtensionRegistry rubyExtensionRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JavaConverterRegistry javaConverterRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SyntaxHighlighterRegistry syntaxHighlighterRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterAllExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String asciidoctorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RubyModule getExtensionsModule() {
        return getAsciidoctorModule().defineOrGetModuleUnder("Extensions");
    }

    private RubyModule getAsciidoctorModule() {
        return rubyRuntime.getModule("Asciidoctor");
    }

    public <T> T convert(String content, Map<String, Object> options, Class<T> expectedResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean containsAttributeWithValue(Map<String, Object> options, String attributeName, String attributeValue) {
        return Optional.ofNullable((Map<String, String>) options.get(Options.ATTRIBUTES)).map(attributes -> attributes.get(attributeName)).map(value -> value.equals(attributeValue)).orElse(Boolean.FALSE);
    }

    @Override
    public String convert(String content, Options options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T convert(String content, Options options, Class<T> expectedResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void convert(Reader contentReader, Writer rendererWriter, Options options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // @Override
    public <T> T convertFile(File file, Map<String, Object> options, Class<T> expectedResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> T adaptReturn(IRubyObject object, Class<T> expectedType) {
        if (NodeConverter.NodeType.DOCUMENT_CLASS.isInstance(object)) {
            if (Document.class.isAssignableFrom(expectedType)) {
                return (T) NodeConverter.createASTNode(object);
            }
            return null;
        } else if (RubyString.class.isInstance(object)) {
            if (String.class.isAssignableFrom(expectedType)) {
                return (T) object.asJavaString();
            }
            return null;
        }
        return RubyUtils.rubyToJava(rubyRuntime, object, expectedType);
    }

    @Override
    public String convertFile(File file, Options options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T convertFile(File file, Options options, Class<T> expectedResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] convertDirectory(Iterable<File> directoryWalker, Options options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] convertFiles(Collection<File> asciidoctorFiles, Options options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Document load(String content, Options options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Document loadFile(File file, Options options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup createGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionGroup createGroup(String groupName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RubyClass getExtensionGroupClass() {
        if (this.extensionGroupClass == null) {
            extensionGroupClass = ExtensionGroupImpl.createExtensionGroupClass(rubyRuntime);
        }
        return extensionGroupClass;
    }

    @Override
    public void log(LogRecord logRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
