package org.asciidoctor.arquillian;

import org.junit.rules.TemporaryFolder;

public class ScopedTemporaryFolder {

    private TemporaryFolder sharedTemporaryFolder;

    private TemporaryFolder unsharedTemporaryFolder;

    public TemporaryFolder getSharedTemporaryFolder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSharedTemporaryFolder(TemporaryFolder sharedTemporaryFolder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TemporaryFolder getUnsharedTemporaryFolder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUnsharedTemporaryFolder(TemporaryFolder unsharedTemporaryFolder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
