package org.asciidoctor.cli;

import com.beust.jcommander.Parameter;
import org.asciidoctor.Attributes;
import org.asciidoctor.AttributesBuilder;
import org.asciidoctor.Options;
import org.asciidoctor.SafeMode;
import org.asciidoctor.log.Severity;
import org.jruby.Ruby;
import org.jruby.RubyHash;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class AsciidoctorCliOptions {

    public static final String LOAD_PATHS = "-I";

    public static final String REQUIRE = "-r";

    public static final String QUIET = "-q";

    public static final String WARNINGS = "-w";

    public static final String ATTRIBUTE = "-a";

    public static final String HELP = "-h";

    public static final String DESTINATION_DIR = "-D";

    public static final String SOURCE_DIR = "-R";

    public static final String BASE_DIR = "-B";

    public static final String TEMPLATE_DIR = "-T";

    public static final String TEMPLATE_ENGINE = "-E";

    public static final String COMPACT = "-C";

    public static final String EMBEDDED = "-e";

    public static final String NO_HEADER_FOOTER = "-s";

    public static final String SECTION_NUMBERS = "-n";

    public static final String SAFE = "-S";

    public static final String OUTFILE = "-o";

    public static final String DOCTYPE = "-d";

    public static final String BACKEND = "-b";

    public static final String VERSION = "-V";

    public static final String VERBOSE = "-v";

    public static final String TIMINGS = "-t";

    public static final char ATTRIBUTE_SEPARATOR = '=';

    @Parameter(names = { VERBOSE, "--verbose" }, description = "enable verbose mode")
    private boolean verbose = false;

    @Parameter(names = { TIMINGS, "--timings" }, description = "enable timings mode")
    private boolean timings = false;

    @Parameter(names = { VERSION, "--version" }, description = "display the version and runtime environment")
    private boolean version = false;

    @Parameter(names = { BACKEND, "--backend" }, description = "set output format backend")
    private String backend;

    @Parameter(names = { DOCTYPE, "--doctype" }, description = "document type to use when rendering output: [article, book, inline] (default: article)")
    private String doctype;

    @Parameter(names = { OUTFILE, "--out-file" }, description = "output file (default: based on input file path); use - to output to STDOUT")
    private String outFile;

    @Parameter(names = { "--safe" }, description = "set safe mode level to safe (default: unsafe)")
    private boolean safe = false;

    @Parameter(names = { SAFE, "--safe-mode" }, converter = SafeModeConverter.class, description = "set safe mode level explicitly: [unsafe, safe, server, secure] (default: unsafe)")
    private SafeMode safeMode = SafeMode.UNSAFE;

    @Parameter(names = { NO_HEADER_FOOTER, "--no-header-footer" }, description = "suppress output of header and footer")
    private boolean noHeaderFooter = false;

    @Parameter(names = { EMBEDDED, "--embedded" }, description = "suppress enclosing document structure and output an embedded document")
    private boolean embedded = false;

    @Parameter(names = { SECTION_NUMBERS, "--section-numbers" }, description = "auto-number section titles; disabled by default")
    private boolean sectionNumbers = false;

    @Parameter(names = { "--eruby" }, description = "specify eRuby implementation to render built-in templates: [erb, erubis]; default erb")
    private String eruby;

    @Parameter(names = { COMPACT, "--compact" }, description = "compact the output by removing blank lines")
    private boolean compact = false;

    @Parameter(names = { TEMPLATE_ENGINE, "--template-engine" }, description = "template engine to use for the custom render templates (loads gem on demand)")
    private String templateEngine;

    @Parameter(names = { TEMPLATE_DIR, "--template-dir" }, description = "directory containing custom render templates the override the built-in set")
    private List<String> templateDir;

    @Parameter(names = { BASE_DIR, "--base-dir" }, description = "base directory containing the document and resources (default: directory of source file)")
    private String baseDir;

    @Parameter(names = { DESTINATION_DIR, "--destination-dir" }, description = "destination output directory (default: directory of source file)")
    private String destinationDir;

    @Parameter(names = { SOURCE_DIR, "--source-dir" }, description = "source directory (requires destination directory)")
    private String sourceDir;

    @Parameter(names = { "--trace" }, description = "include backtrace information on errors")
    private boolean trace = false;

    @Parameter(names = { HELP, "--help" }, help = true, description = "show this message")
    private boolean help = false;

    @Parameter(names = { ATTRIBUTE, "--attribute" }, description = "a list of attributes, in the form key or key=value pair, to set on the document")
    private List<String> attributes = new ArrayList<>();

    @Parameter(names = { QUIET, "--quiet" }, description = "suppress warnings")
    private boolean quiet = false;

    @Parameter(names = { WARNINGS, "--warnings" }, description = "suppress warnings")
    private boolean warnings = false;

    @Parameter(names = { "--failure-level" }, converter = SeverityConverter.class, description = "set minimum log level that yields a non-zero exit code.")
    private Severity failureLevel = Severity.FATAL;

    @Parameter(names = { REQUIRE, "--require" }, description = "require the specified library before executing the processor (using require)")
    private List<String> require;

    @Parameter(names = { "-cp", "-classpath", "--classpath" }, description = "add a directory to the classpath may be specified more than once")
    private String classPath;

    @Parameter(names = { LOAD_PATHS, "--load-path" }, description = "add a directory to the $LOAD_PATH may be specified more than once")
    private String loadPath;

    @Parameter(description = "input files; use - to read from STDIN")
    private List<String> parameters = new ArrayList<>();

    public boolean isQuiet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Severity getFailureLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRequire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRequire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClassPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getClassPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLoadPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getLoadPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVerbose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTimings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBackend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDoctype() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDoctypeOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOutFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOutFileOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSafe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SafeMode getSafeMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoHeaderFooter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSectionNumbers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEruby() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCompact() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTemplateDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTemplateDirOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBaseDirOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDestinationDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDestinationDirOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSourceDirOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTemplateEngineOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isInputStdin() {
        return getParameters().size() == 1 && "-".equals(getParameters().get(0));
    }

    private boolean isOutputStdout() {
        return "-".equals(getOutFile());
    }

    private boolean isInPlaceRequired() {
        return !isOutFileOption() && !isDestinationDirOption() && !isOutputStdout();
    }

    public RubyHash parse(Ruby ruby) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the attributes injected as List<String> into a structured
     * {@link Attributes} instance.
     */
    // FIXME Should be private, made protected for testing.
    Attributes buildAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> splitByPathSeparator(String path) {
        if (isEmpty(path)) {
            return Collections.emptyList();
        }
        StringTokenizer tokenizer = new StringTokenizer(path, File.pathSeparator);
        List<String> ret = new ArrayList<>();
        while (tokenizer.hasMoreTokens()) {
            ret.add(tokenizer.nextToken());
        }
        return ret;
    }

    private static boolean isEmpty(String path) {
        return path == null || path.trim().isEmpty();
    }
}
