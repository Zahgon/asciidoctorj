package org.asciidoctor.jruby.extension.internal;

import org.asciidoctor.Options;
import org.asciidoctor.ast.Block;
import org.asciidoctor.ast.Cell;
import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.ContentModel;
import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.ast.Cursor;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.ListItem;
import org.asciidoctor.ast.PhraseNode;
import org.asciidoctor.ast.Row;
import org.asciidoctor.ast.Section;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.ast.Table;
import org.asciidoctor.extension.Processor;
import org.asciidoctor.extension.Reader;
import org.asciidoctor.jruby.ast.impl.ColumnImpl;
import org.asciidoctor.jruby.ast.impl.ContentNodeImpl;
import org.asciidoctor.jruby.ast.impl.CursorImpl;
import org.asciidoctor.jruby.ast.impl.DescriptionListImpl;
import org.asciidoctor.jruby.ast.impl.DocumentImpl;
import org.asciidoctor.jruby.ast.impl.ListImpl;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.asciidoctor.jruby.ast.impl.RowImpl;
import org.asciidoctor.jruby.ast.impl.StructuralNodeImpl;
import org.asciidoctor.jruby.internal.JRubyAsciidoctor;
import org.asciidoctor.jruby.internal.JRubyRuntimeContext;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.asciidoctor.jruby.internal.RubyObjectWrapper;
import org.asciidoctor.jruby.internal.RubyUtils;
import org.asciidoctor.log.LogRecord;
import org.jruby.Ruby;
import org.jruby.RubyArray;
import org.jruby.RubyClass;
import org.jruby.RubyFixnum;
import org.jruby.RubyHash;
import org.jruby.RubySymbol;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JRubyProcessor implements Processor {

    private JRubyAsciidoctor asciidoctor;

    public static final String CONTENT_MODEL_EMPTY = ":empty";

    protected Map<String, Object> config;

    /**
     * The config map must not be reset once configFinalized is true.
     * With the Asciidoctor Ruby implementation this flag will be set to
     * true after the Ruby part of the extension is initialized.
     */
    private boolean configFinalized = false;

    public JRubyProcessor() {
        this(new HashMap<>());
    }

    public JRubyProcessor(Map<String, Object> config) {
        this.config = new HashMap<>(config);
    }

    @Override
    public Map<String, Object> getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void setConfig(Map<String, Object> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void updateConfig(Map<String, Object> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setConfigFinalized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table createTable(StructuralNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table createTable(StructuralNode parent, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Row createTableRow(Table parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Column createTableColumn(Table parent, int index, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cell createTableCell(Column column, Document innerDocument, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cell createTableCell(Column column, String text, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, String content, Map<String, Object> attributes, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, List<String> content, Map<String, Object> attributes, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhraseNode createPhraseNode(ContentNode parent, String context, List<String> text, Map<String, Object> attributes, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhraseNode createPhraseNode(ContentNode parent, String context, String text, Map<String, Object> attributes, Map<String, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<Object, Object> filterBlockOptions(StructuralNode parent, Map<Object, Object> options, String... optionNames) {
        final Map<Object, Object> copy = new HashMap<>(options);
        final Ruby ruby = JRubyRuntimeContext.get(parent);
        for (String optionName : optionNames) {
            final Object optionValue = copy.get(optionName);
            if (optionValue != null) {
                if (optionValue instanceof String) {
                    copy.put(optionName, getRubySymbol(ruby, (String) optionValue));
                } else if (optionValue instanceof List) {
                    List valueList = (List) optionValue;
                    List newValueList = new ArrayList(valueList.size());
                    for (Object v : valueList) {
                        if (v instanceof String) {
                            newValueList.add(getRubySymbol(ruby, (String) v));
                        } else {
                            newValueList.add(v);
                        }
                    }
                    copy.put(optionName, newValueList);
                }
            }
        }
        return copy;
    }

    private RubySymbol getRubySymbol(Ruby ruby, String s) {
        return ruby.newSymbol(s.startsWith(":") ? s.substring(1) : s);
    }

    @Override
    public Section createSection(StructuralNode parent, Integer level, boolean numbered, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an inner document for the given parent document.
     * Inner documents are used for tables cells with style {@code asciidoc}.
     *
     * @param parentDocument The parent document of the new document.
     * @return A new inner document.
     */
    @Override
    public Document createDocument(Document parentDocument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public org.asciidoctor.ast.List createList(StructuralNode parent, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public org.asciidoctor.ast.List createList(StructuralNode parent, String context, Map<String, Object> attributes, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public org.asciidoctor.ast.List createList(StructuralNode parent, String context, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListItem createListItem(final org.asciidoctor.ast.List parent, final String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListItem createListItem(final org.asciidoctor.ast.DescriptionList parent, final String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the given raw asciidoctor content, parses it and appends it as children to the given parent block.
     * <p>The following example will add two paragraphs with the role {@code newcontent} to all top
     * level sections of a document:
     * <pre>
     *     <verbatim>
     * Asciidoctor asciidoctor = ...
     * asciidoctor.javaExtensionRegistry().treeprocessor(new Treeprocessor() {
     *     DocumentRuby process(DocumentRuby document) {
     *         for (AbstractBlock block: document.getBlocks()) {
     *             if (block instanceof Section) {
     *                 parseContent(block, Arrays.asList(new String[]{
     *                                             "[newcontent]",
     *                                             "This is new content"
     *                                             "",
     *                                             "[newcontent]",
     *                                             "This is also new content"}));
     *             }
     *         }
     *     }
     * });
     *     </verbatim>
     * </pre>
     *
     * @param parent The block to which the parsed content should be added as children.
     * @param lines  Raw asciidoctor content
     */
    @Override
    public void parseContent(StructuralNode parent, List<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Cursor newCursor(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Cursor newCursor(String file, String dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Cursor newCursor(String file, String dir, int lineNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reader newReader(List<String> source, Cursor cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reader newReader(List<String> source, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reader newReader(List<String> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reader newReader(List<String> source, Cursor cursor, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class Parser extends RubyObjectWrapper {

        private final Reader reader;

        private final StructuralNode parent;

        public Parser(Ruby runtime, StructuralNode parent, Reader reader) {
            super(runtime.getModule("Asciidoctor").getClass("Parser"));
            this.reader = reader;
            this.parent = parent;
        }

        public StructuralNode nextBlock() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public Column createTableColumn(Table parent, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cell createTableCell(Column column, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cell createTableCell(Column column, Document innerDocument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, String content, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, List<String> content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Block createBlock(StructuralNode parent, String context, List<String> content, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Section createSection(StructuralNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Section createSection(StructuralNode parent, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Section createSection(StructuralNode parent, boolean numbered, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Section createSection(StructuralNode parent, int level, boolean numbered, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhraseNode createPhraseNode(ContentNode parent, String context, List<String> text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhraseNode createPhraseNode(ContentNode parent, String context, List<String> text, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhraseNode createPhraseNode(ContentNode parent, String context, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhraseNode createPhraseNode(ContentNode parent, String context, String text, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JRubyAsciidoctor getAsciidoctor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsciidoctor(JRubyAsciidoctor asciidoctor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T unwrap(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(LogRecord logRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
