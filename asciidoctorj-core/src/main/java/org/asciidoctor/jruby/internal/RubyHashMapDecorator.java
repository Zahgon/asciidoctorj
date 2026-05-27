package org.asciidoctor.jruby.internal;

import org.asciidoctor.jruby.ast.impl.NodeConverter;
import org.jruby.Ruby;
import org.jruby.RubyClass;
import org.jruby.RubyHash;
import org.jruby.RubyString;
import org.jruby.RubySymbol;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class RubyHashMapDecorator implements Map<String, Object> {

    private final RubyHash rubyHash;

    private final Ruby rubyRuntime;

    private RubyClass abstractNodeClass;

    private Class rubyKeyType;

    public RubyHashMapDecorator(RubyHash rubyHash) {
        this(rubyHash, RubySymbol.class);
    }

    /**
     * Wrap a RubyHash map that uses a key of type `rubyKeyType`.
     *
     * Regardless of `rubyKeyType`, the wrapper will always use Java String
     * as the exposed key type and coerce internally as appropriate.
     *
     * @param rubyHash hash map to wrap
     * @param rubyKeyType key type, valid values: RubySymbol.class or String.class
     */
    public RubyHashMapDecorator(RubyHash rubyHash, Class rubyKeyType) {
        this.rubyRuntime = rubyHash.getRuntime();
        this.rubyHash = rubyHash;
        if (rubyKeyType != RubySymbol.class && rubyKeyType != String.class) {
            throw new UnsupportedOperationException("key type must be either RubySymbol or String");
        }
        this.rubyKeyType = rubyKeyType;
    }

    private Object coerceKey(String key) {
        if (rubyKeyType == RubySymbol.class) {
            return rubyHash.getRuntime().getSymbolTable().getSymbol(key);
        }
        return key;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object put(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putAll(Map<? extends String, ?> m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<Object> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Entry<String, Object>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Object> createJavaMap() {
        Map<String, Object> copy = new HashMap<String, Object>();
        Set<Entry<Object, Object>> rubyEntrySet = rubyHash.entrySet();
        for (Map.Entry<Object, Object> o : rubyEntrySet) {
            String key = null;
            Object value;
            Object rubyKey = o.getKey();
            Object rubyValue = o.getValue();
            if (rubyKey instanceof RubySymbol) {
                key = ((RubySymbol) rubyKey).asJavaString();
            } else if (rubyKey instanceof RubyString) {
                key = ((RubyString) rubyKey).asJavaString();
            } else if (rubyKey instanceof String) {
                key = (String) rubyKey;
            } else if (rubyKey instanceof Long) {
                // Skip it silently, it is a positional attribute
            } else {
                throw new IllegalStateException("Did not expect key " + rubyKey + " of type " + rubyKey.getClass());
            }
            if (key != null) {
                value = convertRubyValue(rubyValue);
                copy.put(key, value);
            }
        }
        return copy;
    }

    private Object convertRubyValue(Object rubyValue) {
        if (rubyValue == null) {
            return null;
        } else if (rubyValue instanceof IRubyObject) {
            IRubyObject rubyObject = (IRubyObject) rubyValue;
            if (RubyClass.KindOf.DEFAULT_KIND_OF.isKindOf(rubyObject, getAbstractNodeClass())) {
                return NodeConverter.createASTNode(rubyObject);
            }
            if (rubyObject instanceof RubySymbol) {
                return ":" + rubyObject.asString();
            }
            return JavaEmbedUtils.rubyToJava((IRubyObject) rubyValue);
        } else {
            return rubyValue;
        }
    }

    private RubyClass getAbstractNodeClass() {
        RubyClass ret = abstractNodeClass;
        if (ret == null) {
            ret = rubyRuntime.getModule("Asciidoctor").getClass("AbstractNode");
            abstractNodeClass = ret;
        }
        return ret;
    }

    private IRubyObject convertJavaValue(Object value) {
        if (value == null) {
            return null;
        } else if (value instanceof String && ((String) value).startsWith(":")) {
            return rubyHash.getRuntime().getSymbolTable().getSymbol(((String) value).substring(1));
        } else {
            return JavaEmbedUtils.javaToRuby(rubyHash.getRuntime(), value);
        }
    }

    RubyHash getRubyHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
