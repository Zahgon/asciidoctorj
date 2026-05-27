package org.asciidoctor.arquillian;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.arquillian.api.Shared;
import org.asciidoctor.arquillian.api.Unshared;
import org.asciidoctor.jruby.AsciidoctorJRuby;
import org.asciidoctor.junit.ClasspathResources;
import org.jboss.arquillian.core.api.InstanceProducer;
import org.jboss.arquillian.core.api.annotation.ApplicationScoped;
import org.jboss.arquillian.core.api.annotation.Inject;
import org.jboss.arquillian.core.api.annotation.Observes;
import org.jboss.arquillian.test.api.ArquillianResource;
import org.jboss.arquillian.test.spi.event.suite.After;
import org.jboss.arquillian.test.spi.event.suite.AfterClass;
import org.jboss.arquillian.test.spi.event.suite.Before;
import org.jboss.arquillian.test.spi.event.suite.BeforeClass;
import org.junit.rules.TemporaryFolder;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class AsciidoctorTestObserver {

    @Inject
    @ApplicationScoped
    private InstanceProducer<ScopedAsciidoctor> scopedAsciidoctor;

    @Inject
    @ApplicationScoped
    private InstanceProducer<ScopedTemporaryFolder> scopedTemporaryFolder;

    @Inject
    @ApplicationScoped
    private InstanceProducer<ClasspathResources> classpathResourcesInstanceProducer;

    public void beforeTestClassCreateScopedResourceHolder(@Observes(precedence = 100) BeforeClass beforeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void beforeTestClassCreateSharedAsciidoctorInstance(@Observes(precedence = -100) BeforeClass beforeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void beforeTestClassCreateSharedTemporaryFolder(@Observes(precedence = -100) BeforeClass beforeClass) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void beforeTestClassCreateClasspathResources(@Observes BeforeClass beforeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void beforeTestCreateUnsharedAsciidoctorInstance(@Observes(precedence = 5) Before before) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void beforeTestCreateUnsharedTemporaryFolder(@Observes(precedence = 5) Before before) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void afterTestShutdownUnsharedAsciidoctorInstance(@Observes After after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void afterTestShutdownUnsharedTemporaryFolderInstance(@Observes After after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void afterTestClassShutdownSharedAsciidoctorInstance(@Observes AfterClass afterClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void afterTestClassShutdownSharedTemporaryFolderInstance(@Observes AfterClass afterClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isSharedInstanceRequired(Class<?> testClass, Class<?> resourceClass) {
        for (Field f : SecurityActions.getFieldsWithAnnotation(testClass, ArquillianResource.class)) {
            ArquillianResource arquillianResource = SecurityActions.getAnnotation(f, ArquillianResource.class);
            if (f.getType() == resourceClass && arquillianResource.value() == Shared.class) {
                return true;
            }
        }
        return false;
    }

    private boolean isUnsharedInstanceRequired(Class<?> testClass, Class<?> resourceClass) {
        for (Field f : SecurityActions.getFieldsWithAnnotation(testClass, ArquillianResource.class)) {
            ArquillianResource arquillianResource = SecurityActions.getAnnotation(f, ArquillianResource.class);
            if (f.getType() == resourceClass && (arquillianResource.value() == ArquillianResource.class || arquillianResource.value() == Unshared.class)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSharedInstanceRequired(Method testMethod, Class<?> resourceClass) {
        for (int i = 0; i < testMethod.getParameterTypes().length; i++) {
            if (testMethod.getParameterTypes()[i] == resourceClass) {
                ArquillianResource arquillianResource = AnnotationUtils.filterAnnotation(testMethod.getParameterAnnotations()[i], ArquillianResource.class);
                if (arquillianResource != null && arquillianResource.value() == Unshared.class) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isUnsharedInstanceRequired(Method testMethod, Class<?> resourceClass) {
        for (int i = 0; i < testMethod.getParameterTypes().length; i++) {
            if (testMethod.getParameterTypes()[i] == resourceClass) {
                ArquillianResource arquillianResource = AnnotationUtils.filterAnnotation(testMethod.getParameterAnnotations()[i], ArquillianResource.class);
                if (arquillianResource != null && (// Default value is ArquillianResoure.class is Unshared
                arquillianResource.value() == ArquillianResource.class || arquillianResource.value() == Unshared.class)) {
                    return true;
                }
            }
        }
        return false;
    }
}
