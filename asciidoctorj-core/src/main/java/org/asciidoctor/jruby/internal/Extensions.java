package org.asciidoctor.jruby.internal;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

public final class Extensions {

    private Extensions() {
    }

    public static <T> Constructor<T> findConstructorWithMostMatchingArguments(Class<T> clazz, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isConstructorCandidate(Constructor<?> constructor, Object... args) {
        if (constructor.getParameterTypes().length > args.length) {
            return false;
        }
        Class<?>[] constructorParameterTypes = constructor.getParameterTypes();
        for (int i = 0; i < constructorParameterTypes.length; i++) {
            if (args[i] != null && !constructorParameterTypes[i].isAssignableFrom(args[i].getClass())) {
                return false;
            }
        }
        return true;
    }
}
