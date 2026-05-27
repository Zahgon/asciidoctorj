package org.asciidoctor.extension;

import org.asciidoctor.ast.StructuralNode;
import java.util.HashMap;
import java.util.Map;

public abstract class BlockProcessor extends BaseProcessor {

    protected String name;

    public BlockProcessor() {
        this(null);
    }

    public BlockProcessor(String name) {
        this(name, new HashMap<>());
    }

    public BlockProcessor(String name, Map<String, Object> config) {
        super(config);
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Object process(StructuralNode parent, Reader reader, Map<String, Object> attributes);
}
