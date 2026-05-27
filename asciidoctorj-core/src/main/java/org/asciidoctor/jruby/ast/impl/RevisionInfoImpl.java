package org.asciidoctor.jruby.ast.impl;

import java.util.Map;
import org.asciidoctor.ast.RevisionInfo;

public class RevisionInfoImpl implements RevisionInfo {

    private static String REV_DATE_ATTRIBUTE_NAME = "revdate";

    private static String REV_NUMBER_ATTRIBUTE_NAME = "revnumber";

    private static String REV_REMARK_ATTRIBUTE_NAME = "revremark";

    private String date;

    private String number;

    private String remark;

    public static RevisionInfo getInstance(Map<String, Object> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDate(String date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumber(String number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRemark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemark(String remark) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
