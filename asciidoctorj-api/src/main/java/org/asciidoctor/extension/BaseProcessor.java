package org.asciidoctor.extension;

import org.asciidoctor.Options;
import org.asciidoctor.ast.Block;
import org.asciidoctor.ast.Cell;
import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.ast.Cursor;
import org.asciidoctor.ast.DescriptionList;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.ListItem;
import org.asciidoctor.ast.PhraseNode;
import org.asciidoctor.ast.Row;
import org.asciidoctor.ast.Section;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.ast.Table;
import org.asciidoctor.log.LogRecord;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;

public class BaseProcessor implements Processor {

    private static final ProcessorFactory processorFactory;

    static {
        Iterator<ProcessorFactory> iterator = ServiceLoader.load(ProcessorFactory.class).iterator();
        if (!iterator.hasNext()) {
            iterator = ServiceLoader.load(ProcessorFactory.class, BaseProcessor.class.getClassLoader()).iterator();
        }
        processorFactory = iterator.next();
    }

    private final Processor delegate;

    public BaseProcessor() {
        this(new HashMap<>());
    }

    public BaseProcessor(Map<String, Object> config) {
        this.delegate = processorFactory.createProcessorDelegate();
        this.delegate.setConfig(config);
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

    @Override
    public final <T> T unwrap(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void log(LogRecord logRecord) {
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

    @Override
    public Section createSection(StructuralNode parent, Integer level, boolean numbered, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Document createDocument(Document parentDocument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListItem createListItem(org.asciidoctor.ast.List parent, String text) {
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
    public ListItem createListItem(DescriptionList parent, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void parseContent(StructuralNode parent, List<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cursor newCursor(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cursor newCursor(String file, String dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cursor newCursor(String file, String dir, int lineno) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Reader newReader(List<String> source, Cursor cursor, Map<Object, Object> options) {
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

    // REMIND: Could be default method but Groovy (with compileStatic does not resolve default methods)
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
    public Block createBlock(StructuralNode parent, String context, String content, Map<String, Object> attributes, Map<Object, Object> options) {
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
    public Block createBlock(StructuralNode parent, String context, List<String> content, Map<String, Object> attributes, Map<Object, Object> options) {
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
}
