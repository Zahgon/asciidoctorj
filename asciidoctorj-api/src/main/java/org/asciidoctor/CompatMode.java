package org.asciidoctor;

public enum CompatMode {

    DEFAULT("default"), LEGACY("legacy");

    private String mode;

    private CompatMode(String mode) {
        this.mode = mode;
    }

    public String getMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
