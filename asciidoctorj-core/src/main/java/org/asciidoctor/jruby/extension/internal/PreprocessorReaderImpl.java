package org.asciidoctor.jruby.extension.internal;

import org.asciidoctor.ast.Document;
import org.asciidoctor.extension.PreprocessorReader;
import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.jruby.RubyHash;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.Map;

public class PreprocessorReaderImpl extends ReaderImpl implements PreprocessorReader {

    public PreprocessorReaderImpl(IRubyObject rubyNode) {
        super(rubyNode);
    }

    @Override
    public void pushInclude(String data, String file, String path, int lineNumber, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Document getDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
