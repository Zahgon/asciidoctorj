package org.asciidoctor.extension;

import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.ast.StructuralNode;
import java.util.HashMap;
import java.util.Map;

public abstract class MacroProcessor<R extends ContentNode> extends BaseProcessor {

    protected String name;

    public MacroProcessor(String name) {
        this(name, new HashMap<>());
    }

    public MacroProcessor(String name, Map<String, Object> config) {
        super(config);
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Object, Object> options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract R process(StructuralNode parent, String target, Map<String, Object> attributes);
}
