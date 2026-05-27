package org.asciidoctor.jruby.internal;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.jruby.Ruby;
import org.jruby.RubyArray;
import org.jruby.RubyHash;
import org.jruby.RubyString;
import org.jruby.RubySymbol;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.builtin.IRubyObject;

public class RubyHashUtil {

    private RubyHashUtil() {
        super();
    }

    public static RubyHash convertMapToRubyHashWithSymbolsIfNecessary(Ruby rubyRuntime, Map<Object, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RubyHash convertMapToRubyHashWithSymbols(Ruby rubyRuntime, Map<String, Object> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RubyHash convertMapToRubyHashWithStrings(Ruby rubyRuntime, Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNotARubySymbol(Object keyType) {
        return keyType instanceof CharSequence;
    }

    public static Map<Object, Object> convertRubyHashMapToMap(Map<? super String, Object> rubyHashMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Object> convertRubyHashMapToStringObjectMap(RubyHash rubyHashMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String toJavaString(RubySymbol element) {
        return element.asJavaString();
    }

    private static Object toJavaObject(Object rubyObject) {
        if (rubyObject instanceof IRubyObject) {
            IRubyObject iRubyObject = (IRubyObject) rubyObject;
            return JavaEmbedUtils.rubyToJava(iRubyObject);
        }
        return rubyObject;
    }

    private static IRubyObject toRubyObject(Ruby rubyRuntime, Object value) {
        if (value instanceof List) {
            return toRubyArray(rubyRuntime, (List<Object>) value);
        } else if (value instanceof Map) {
            return convertMapToRubyHashWithStrings(rubyRuntime, (Map<String, Object>) value);
        } else {
            if (isNotARubySymbol(value)) {
                CharSequence stringValue = ((CharSequence) value);
                if (stringValue.length() > 0 && stringValue.charAt(0) == ':') {
                    return RubyUtils.toSymbol(rubyRuntime, stringValue.subSequence(1, stringValue.length()).toString());
                }
            }
            IRubyObject iRubyObject = JavaEmbedUtils.javaToRuby(rubyRuntime, value);
            return iRubyObject;
        }
    }

    private static IRubyObject toRubyArray(Ruby rubyRuntime, List<Object> values) {
        RubyArray rubyArray = RubyArray.newArray(rubyRuntime, values.size());
        for (Object value : values) {
            rubyArray.add(toRubyObject(rubyRuntime, value));
        }
        return rubyArray;
    }

    public static RubyHash toNoneSymbolsRubyHash(Ruby rubyRuntime, Map<String, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
