package org.asciidoctor.jruby.ast.impl;

import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.ast.Document;
import org.asciidoctor.jruby.internal.RubyAttributesMapDecorator;
import org.asciidoctor.jruby.internal.RubyHashUtil;
import org.asciidoctor.jruby.internal.RubyObjectWrapper;
import org.jruby.RubyHash;
import org.jruby.javasupport.JavaEmbedUtils;
import org.jruby.runtime.builtin.IRubyObject;
import java.util.List;
import java.util.Map;

public abstract class ContentNodeImpl extends RubyObjectWrapper implements ContentNode {

    public ContentNodeImpl(IRubyObject rubyNode) {
        super(rubyNode);
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setContext(String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContentNode getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Document getDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNodeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(Object name, Object defaultValue, boolean inherit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(Object name, Object defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(Object name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAttribute(Object name, Object expected, boolean inherit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAttribute(Object name, Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasAttribute(Object name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasAttribute(Object name, boolean inherited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean setAttribute(Object name, Object value, boolean overwrite) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOption(Object name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRole(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addRole(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeRole(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReftext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReftext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String iconUri(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String mediaUri(String target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String imageUri(String targetImage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String imageUri(String targetImage, String assetDirKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readAsset(String path, Map<Object, Object> opts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String normalizeWebPath(String path, String start, boolean preserveUriTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
