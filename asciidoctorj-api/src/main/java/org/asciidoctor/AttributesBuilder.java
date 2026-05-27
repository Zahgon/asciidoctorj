package org.asciidoctor;

import java.net.URI;
import java.util.Date;

public class AttributesBuilder {

    private final Attributes attributes = new Attributes();

    AttributesBuilder() {
        super();
    }

    /**
     * Source language attribute.
     * @param sourceLanguage value.
     * @return this instance.
     */
    public AttributesBuilder sourceLanguage(String sourceLanguage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Skips front matter.
     * @param skipFrontMatter value.
     * @return this instance.
     */
    public AttributesBuilder skipFrontMatter(boolean skipFrontMatter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets ignore undefined flag so lines are kept when they contain a reference to a missing attribute.
     * @param ignoreUndefinedAttributes value.
     * @return this instance.
     */
    public AttributesBuilder ignoreUndefinedAttributes(boolean ignoreUndefinedAttributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets max include depth attribute.
     * @param maxIncludeDepth value.
     * @return this instance.
     */
    public AttributesBuilder maxIncludeDepth(int maxIncludeDepth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets sect num levels attribute.
     * @param sectnumlevels value.
     * @return this instance.
     */
    public AttributesBuilder sectNumLevels(int sectnumlevels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets attribute missing attribute. (Possible values skip, drop, drop-line)
     * @param attributeMissing value.
     * @return this instance.
     */
    public AttributesBuilder attributeMissing(String attributeMissing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets attribute undefined attribute. (Possible values skip, drop, drop-line)
     * @param attributeUndefined value.
     * @return this instance.
     */
    public AttributesBuilder attributeUndefined(String attributeUndefined) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets setanchor flag.
     * @param setAnchors value.
     * @return this instance.
     */
    public AttributesBuilder setAnchors(boolean setAnchors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the untitled label value.
     * @param untitledLabel value.
     * @return this instance.
     */
    public AttributesBuilder untitledLabel(String untitledLabel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets table of contents attribute.
     * @param placement where toc is rendered.
     * @return this instance.
     */
    public AttributesBuilder tableOfContents(Placement placement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets allow uri read attribute.
     * @param allowUriRead value.
     * @return this instance.
     */
    public AttributesBuilder allowUriRead(boolean allowUriRead) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets backend attribue.
     *
     * @param backend
     *            value.
     * @return this instance.
     */
    public AttributesBuilder backend(String backend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets showtitle value as an alias for notitle!
     *
     * @param showTitle value.
     * @return this instance
     */
    public AttributesBuilder showTitle(boolean showTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets title of document.
     *
     * @param title
     *            for document.
     * @return this instance.
     */
    public AttributesBuilder title(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets doc type attribute.
     *
     * @param docType
     *            value.
     * @return this instance.
     */
    public AttributesBuilder docType(String docType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets image directory.
     *
     * @param imagesDir
     *            location.
     * @return this instance.
     */
    public AttributesBuilder imagesDir(String imagesDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets source highlighter processor. It should be supported by asciidoctor.
     *
     * @param sourceHighlighter
     *            name of the source highlighting library (e.g., coderay).
     * @return this instance.
     */
    public AttributesBuilder sourceHighlighter(String sourceHighlighter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets local date for document.
     *
     * @param date
     * @return this instance.
     */
    public AttributesBuilder localDate(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets local time for document.
     *
     * @param time
     * @return this instance.
     */
    public AttributesBuilder localTime(Date time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets doc date for current document.
     *
     * @param date
     * @return this instance.
     */
    public AttributesBuilder docDate(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets doc time for current document.
     *
     * @param time
     * @return this instance.
     */
    public AttributesBuilder docTime(Date time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets if table of contents should be rendered or not
     *
     * @param toc
     *            value
     * @return this instance.
     */
    public AttributesBuilder tableOfContents(boolean toc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets stylesheet name.
     *
     * @param styleSheetName
     *            of css file.
     * @return this instance.
     */
    public AttributesBuilder styleSheetName(String styleSheetName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unsets stylesheet name so document will be generated without style.
     *
     * @return this instance.
     */
    public AttributesBuilder unsetStyleSheet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the styles dir.
     *
     * @param stylesDir
     *            directory.
     * @return this instance.
     */
    public AttributesBuilder stylesDir(String stylesDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets link css attribute.
     *
     * @param linkCss
     *            true if css is linked, false if css is embedded.
     * @return this instance.
     */
    public AttributesBuilder linkCss(boolean linkCss) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets copy css attribute.
     *
     * @param copyCss
     *            true if css should be copied to the output location, false
     *            otherwise.
     * @return this instance.
     */
    public AttributesBuilder copyCss(boolean copyCss) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets which admonition icons to use. Attributes.IMAGE_ICONS constant can be used to use the original icons with images or Attributes.FONT_ICONS for font icons (font-awesome).
     *
     * @param icons
     *            value.
     * @return this instance.
     */
    public AttributesBuilder icons(String icons) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable icon font remote attribute. If enabled, will use the iconfont-cdn value to load the icon font URI; if disabled, will use the iconfont-name value to locate the icon font CSS file
     * @param iconFontRemote true if attribute enabled false otherwise.
     * @return this instance.
     */
    public AttributesBuilder iconFontRemote(boolean iconFontRemote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The URI prefix of the icon font; looks for minified CSS file based on iconfont-name value; used when iconfont-remote is set
     * @param cdnUri uri where css is stored.
     * @return this instance.
     */
    public AttributesBuilder iconFontCdn(URI cdnUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The name of the stylesheet in the stylesdir to load (.css extension added automatically)
     * @param iconFontName stylesheet name without .css extension.
     * @return this instance.
     */
    public AttributesBuilder iconFontName(String iconFontName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets icons directory location.
     *
     * @param iconsDir
     *            location.
     * @return this instance.
     */
    public AttributesBuilder iconsDir(String iconsDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets data-uri attribute.
     *
     * @param dataUri
     *            true if images should be embedded, false otherwise.
     */
    public AttributesBuilder dataUri(boolean dataUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets custom or unlisted attribute to the default value, empty string.
     *
     * @param attributeName
     *            A flag-only attribute, such as "icons"
     * @return this instance.
     */
    public AttributesBuilder attribute(String attributeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Auto-number section titles.
     *
     * @param sectionNumbers
     *            true if numbers should be auto-numbered, false otherwise.
     * @return this instance.
     */
    public AttributesBuilder sectionNumbers(boolean sectionNumbers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets hardbreaks at the end of each line.
     *
     * @param hardbreaks
     *            true if each line should be added a hardbreak, false otherwise.
     * @return this instance.
     */
    public AttributesBuilder hardbreaks(boolean hardbreaks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets cache-uri flag.
     *
     * @param cacheUri
     *            true if URI content should be cached, false otherwise.
     * @return this instance.
     */
    public AttributesBuilder cacheUri(boolean cacheUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets hide-uri-scheme flag.
     *
     * @param hiddenUriScheme
     *            true if URI is hidden, false otherwise.
     * @return this instance.
     */
    public AttributesBuilder hiddenUriScheme(boolean hiddenUriScheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets appendix-caption label.
     *
     * @param appendixCaption
     *            value.
     * @return this instance.
     */
    public AttributesBuilder appendixCaption(String appendixCaption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets math default engine.
     *
     * @param math
     *            value.
     * @return this instance.
     */
    public AttributesBuilder math(String math) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets linkattrs attribute.
     * @param linkAttrs true if Asciidoctor should parse link macro attributes, false otherwise.
     *
     * @return this instance.
     */
    public AttributesBuilder linkAttrs(boolean linkAttrs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets experimental attribute.
     * @param experimental true if experimental features should be enabled, false otherwise.
     */
    public AttributesBuilder experimental(boolean experimental) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets nofooter attribute.
     * @param noFooter true if footer block should not be shown, false otherwise.
     * @return this instance.
     */
    public AttributesBuilder noFooter(boolean noFooter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets compat mode attribute.
     * @param compatMode value.
     * @return this instance.
     */
    public AttributesBuilder compatMode(CompatMode compatMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets custom or unlisted attribute
     *
     * @param attributeName
     * @param attributeValue
     * @return this instance.
     */
    public AttributesBuilder attribute(String attributeName, Object attributeValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets attributes in string form. An example of a valid string would be:
     *
     * 'toc sectnums source-highlighter=coderay'
     *
     * where you are adding three attributes: toc, sectnums and
     * source-highlighter with value coderay.
     *
     * @param attributes
     *            in string format.
     *
     * @return this instance.
     */
    public AttributesBuilder arguments(String attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets attributes in array form. An example of a valid array would be:
     *
     * '['toc', 'sectnums']'
     *
     * where you are adding two attributes: toc and sectnums.
     *
     * @param attributes
     *            in array format.
     *
     * @return this instance.
     */
    public AttributesBuilder arguments(String... attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a valid Attributes instance.
     *
     * @return attributes instance.
     */
    public Attributes build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
