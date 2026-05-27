package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.Author;
import org.jruby.RubyStruct;
import org.jruby.javasupport.JavaEmbedUtils;

public class AuthorImpl implements Author {

    private static final String AUTHOR_KEY_NAME = "name";

    private static final String LASTNAME_KEY_NAME = "lastname";

    private static final String FIRST_NAME_KEY_NAME = "firstname";

    private static final String EMAIL_KEY_NAME = "email";

    private static final String INITIALS_KEY_NAME = "initials";

    private static final String MIDDLE_NAME_KEY_NAME = "middlename";

    private String fullName;

    private String lastName;

    private String firstName;

    private String middleName;

    private String email;

    private String initials;

    public static Author getInstance(RubyStruct authorStruct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String aref(RubyStruct s, String key) {
        return JavaEmbedUtils.rubyToJava(s.aref(s.getRuntime().newString(key)));
    }

    public String getFullName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullName(String fullName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLastName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastName(String lastName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFirstName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstName(String firstName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMiddleName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMiddleName(String middleName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEmail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEmail(String email) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInitials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitials(String initials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
