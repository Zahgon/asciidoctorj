package org.asciidoctor.jruby.internal;

import org.jruby.RubyInstanceConfig;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

class EnvironmentInjector {

    private RubyInstanceConfig config;

    EnvironmentInjector(RubyInstanceConfig config) {
        this.config = config;
    }

    void inject(Map<String, String> environmentVars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
