package org.asciidoctor;

import java.io.File;
import java.io.OutputStream;

/**
 * Fluent Options API for AsciidoctorJ.
 *
 * @see org.asciidoctor.Options
 */
public class OptionsBuilder {

    private final Options options = new Options();

    OptionsBuilder() {
        super();
    }

    /**
     * Sets backend option.
     *
     * @param backend
     *            value.
     * @return this instance.
     */
    public OptionsBuilder backend(String backend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets doctype option.
     * Valid options are <code>article</code>, <code>book</code>,
     * <code>manpage</code> and <code>inline</code>.
     * Default <code>article</code>.
     *
     * @param docType value.
     * @return this instance.
     */
    public OptionsBuilder docType(String docType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets in place attribute.
     *
     * @param inPlace
     *            value.
     * @return this instance.
     */
    public OptionsBuilder inPlace(boolean inPlace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets standalone option.
     *
     * @param standalone <code>true</code> to generate a standalone output document
     *                   (which includes the shell around the body content, such
     *                   as the header and footer).
     *                   Defaults to <code>true</code> when converting a file only,
     *                   otherwise is <code>false</code>.
     * @return this instance.
     */
    public OptionsBuilder standalone(boolean standalone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets template directories.
     *
     * @param templateDirs
     *            directories where templates are stored.
     * @return this instance.
     */
    public OptionsBuilder templateDirs(File... templateDirs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the template engine.
     *
     * @param templateEngine
     *            used to render the document.
     * @return this instance.
     */
    public OptionsBuilder templateEngine(String templateEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets if Asciidoctor should use template cache or not.
     *
     * @param templateCache
     *            true if template cache is required, false otherwise.
     * @return this instance.
     */
    public OptionsBuilder templateCache(boolean templateCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets attributes used for rendering input.
     *
     * @param attributes
     *            map.
     * @return this instance.
     */
    public OptionsBuilder attributes(Attributes attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets to file value. This toggles writing output to a file or returning output
     * as a string. If writing to a string, the header and footer are omitted from the
     * output by default.
     *
     * @param toFile
     *            <code>true</code> to write output to a file, <code>false</code>
     *            to write output to a string.
     * @return this instance.
     */
    public OptionsBuilder toFile(boolean toFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets to file value. This is the destination file name.
     *
     * @param toFile
     *            name of output file.
     * @return this instance.
     */
    public OptionsBuilder toFile(File toFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OptionsBuilder toStream(OutputStream toStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets to dir value. This is the destination directory.
     *
     * @param directory
     *            where output is generated.
     * @return this instance.
     */
    public OptionsBuilder toDir(File directory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets if asciidoctor should create output directory if it does not exist or not.
     *
     * @param mkDirs
     *            true if directory must be created, false otherwise.
     * @return this instance.
     */
    public OptionsBuilder mkDirs(boolean mkDirs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the safe mode.
     *
     * @param safeMode
     *            to run asciidoctor.
     * @return this instance.
     */
    public OptionsBuilder safe(SafeMode safeMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Keeps track of the file and line number for each parsed block.
     * Useful for tooling applications where the association between the converted output and the source file is important.
     *
     * @param sourcemap
     *            value.
     * @return this instance.
     */
    public OptionsBuilder sourcemap(boolean sourcemap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets eruby implementation.
     *
     * @param eruby
     *            implementation.
     * @return this instance.
     */
    public OptionsBuilder eruby(String eruby) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If true, tells the parser to capture images and links in the reference table.
     * Normally only IDs, footnotes and indexterms are included.
     * The reference table is available via the references property on the document AST object.
     * (Experimental).
     *
     * @param catalogAssets
     *            value.
     * @return this instance.
     */
    public OptionsBuilder catalogAssets(boolean catalogAssets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compact the output removing blank lines.
     *
     * @param compact
     *            value.
     * @return this instance.
     */
    public OptionsBuilder compact(boolean compact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If true, the source is parsed eagerly (i.e., as soon as the source is passed to the load or load_file API).
     * If false, parsing is deferred until the parse method is explicitly invoked.
     *
     * @param parse
     *            value.
     * @return this instance.
     */
    public OptionsBuilder parse(boolean parse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets parse header only falg.
     *
     * @param parseHeaderOnly
     *            value.
     * @return this instance.
     */
    public OptionsBuilder parseHeaderOnly(boolean parseHeaderOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a custom or unlisted option.
     *
     * @param option
     *            name.
     * @param value
     *            for given option.
     * @return this instance.
     */
    public OptionsBuilder option(String option, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets base dir for working directory.
     *
     * @param baseDir
     *            working directory.
     * @return this instance.
     */
    public OptionsBuilder baseDir(File baseDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a valid Options instance.
     *
     * @return options instance.
     */
    public Options build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
