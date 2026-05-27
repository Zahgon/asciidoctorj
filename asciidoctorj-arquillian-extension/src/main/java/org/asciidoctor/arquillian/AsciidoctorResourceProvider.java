package org.asciidoctor.arquillian;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.arquillian.api.Shared;
import org.asciidoctor.arquillian.api.Unshared;
import org.asciidoctor.jruby.AsciidoctorJRuby;
import org.jboss.arquillian.core.api.Instance;
import org.jboss.arquillian.core.api.annotation.ApplicationScoped;
import org.jboss.arquillian.core.api.annotation.Inject;
import org.jboss.arquillian.test.api.ArquillianResource;
import org.jboss.arquillian.test.spi.enricher.resource.ResourceProvider;
import java.lang.annotation.Annotation;

public class AsciidoctorResourceProvider implements ResourceProvider {

    @Inject
    @ApplicationScoped
    private Instance<ScopedAsciidoctor> scopedAsciidoctorInstance;

    @Override
    public boolean canProvide(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object lookup(ArquillianResource resource, Annotation... qualifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
