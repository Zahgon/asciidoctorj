package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.jruby.internal.RubyObjectWrapper;
import org.jruby.Ruby;
import org.jruby.RubyArray;
import org.jruby.RubyClass;
import org.jruby.RubyModule;
import org.jruby.java.proxies.RubyObjectHolderProxy;
import org.jruby.runtime.builtin.IRubyObject;

/**
 * A library class that allows to convert nodes from Asciidoctor Ruby
 * to its AsciidoctorJRuby counterparts.
 */
public final class NodeConverter {

    public enum NodeType {

        BLOCK_CLASS("Asciidoctor", "Block"),
        SECTION_CLASS("Asciidoctor", "Section"),
        DOCUMENT_CLASS("Asciidoctor", "Document"),
        INLINE_CLASS("Asciidoctor", "Inline"),
        LIST_CLASS("Asciidoctor", "List") {

            @Override
            public boolean isInstance(IRubyObject object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        DEFINITIONLIST_CLASS("Asciidoctor", "List") {

            @Override
            public boolean isInstance(IRubyObject object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        DEFINITIONLIST_ITEM_CLASS("Array") {

            @Override
            public boolean isInstance(IRubyObject object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        LIST_ITEM_CLASS("Asciidoctor", "ListItem"),
        TABLE_CLASS("Asciidoctor", "Table"),
        TABLE_COLUMN_CLASS("Asciidoctor", "Table", "Column"),
        TABLE_CELL_CLASS("Asciidoctor", "Table", "Cell");

        private String[] path;

        NodeType(String... path) {
            this.path = path;
        }

        public RubyClass getRubyClass(Ruby runtime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static NodeType getNodeType(IRubyObject rubyObject) {
            for (NodeType nodeType : values()) {
                if (nodeType.isInstance(rubyObject)) {
                    return nodeType;
                }
            }
            throw new IllegalArgumentException("Don't know what to do with a " + rubyObject.getMetaClass());
        }

        /**
         * @param object
         * @return {@code true} if the given Ruby object is recognized as this node type.
         */
        public boolean isInstance(IRubyObject object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private NodeConverter() {
    }

    public static ContentNode createASTNode(Ruby runtime, NodeType nodeType, IRubyObject... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContentNode createASTNode(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IRubyObject asRubyObject(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
