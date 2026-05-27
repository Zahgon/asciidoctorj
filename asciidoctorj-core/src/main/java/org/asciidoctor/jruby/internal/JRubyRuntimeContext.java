package org.asciidoctor.jruby.internal;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.jruby.ast.impl.ContentNodeImpl;
import org.jruby.Ruby;
import org.jruby.java.proxies.RubyObjectHolderProxy;
import org.jruby.runtime.builtin.IRubyObject;

/**
 * This class gives access to the Ruby instance that is used by a JRuby Asciidoctor instance.
 *
 * @author alex
 * @author Robert
 */
public class JRubyRuntimeContext {

    private JRubyRuntimeContext() {
    }

    public static Ruby get(Asciidoctor asciidoctor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Ruby get(ContentNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
