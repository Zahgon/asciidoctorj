package org.asciidoctor.arquillian;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

public final class AnnotationUtils {

    private AnnotationUtils() {
    }

    @SuppressWarnings("unchecked")
    public static <T extends Annotation> T filterAnnotation(Annotation[] annotations, Class<T> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
