package org.asciidoctor.jruby;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/**
 * Directory walker that finds all files that match the given glob expression.
 *
 * Code is based on a class of wildcard project
 * (https://code.google.com/p/wildcard/).
 *
 * @author lordofthejars
 */
public class GlobDirectoryWalker implements DirectoryWalker {

    private final File rootDirectory;

    private final File canonicalRootDir;

    private final List<File> matches = new ArrayList<File>();

    private final String globExpression;

    public GlobDirectoryWalker(String globExpression) {
        // Determine leading part that is unglobbed, i.e. does not contain a '*'.
        int indexOfUnglobbedPart = findIndexOfUnglobbedPart(globExpression);
        String unglobbedPart = globExpression.substring(0, indexOfUnglobbedPart + 1);
        this.rootDirectory = unglobbedPart.isEmpty() ? null : new File(unglobbedPart);
        this.globExpression = globExpression.substring(indexOfUnglobbedPart + 1);
        checkInput(rootDirectory);
        this.canonicalRootDir = getCanonicalPath(Optional.ofNullable(rootDirectory).orElseGet(() -> new File(".")));
    }

    /**
     * This method computes the index of the last separator that splits
     * the given glob expression into a leading part not containing wildcards
     * and a trailing part containing wildcards.
     * The last part of the path will never be counted to the leading part.
     *
     * <p>Example</p>
     * <code><pre>
     *     src/main/asciidoc/*.adoc
     *                      ^ 17
     *     /tmp/test.adoc
     *         ^ 4
     *     /test.adoc
     *     ^ 0
     *     *.adoc
     *    ^ -1
     * </pre></code>
     *
     * @param globExpression e.g. {@code src/main/asciidoc/*.adoc}, {@code *.adoc},
     * {@code /tmp/test.adoc}
     * @return The index of the last separator char that splits the string into an unglobbed and a globbed part.
     * If there is no unglobbed part or the string is only a file name the method returns {@code -1}
     */
    private int findIndexOfUnglobbedPart(String globExpression) {
        int result = -1;
        for (int i = 0; i < globExpression.length(); i++) {
            switch(globExpression.charAt(i)) {
                case '/':
                case '\\':
                    result = i;
                    break;
                case '*':
                    return result;
                default:
            }
        }
        // There is apparently no wildcard in the path, let the directory part be the path
        // and the glob part only the filename
        return result;
    }

    @Override
    public List<File> scan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkInput(File rootDir) {
        if (rootDir == null) {
            return;
        }
        if (!rootDir.exists()) {
            throw new IllegalArgumentException("Directory does not exist: " + rootDir);
        }
        if (!rootDir.isDirectory()) {
            throw new IllegalArgumentException("File must be a directory: " + rootDir);
        }
    }

    private File getCanonicalPath(File rootDir) {
        try {
            rootDir = rootDir.getCanonicalFile();
        } catch (IOException ex) {
            throw new IllegalArgumentException("Error determining canonical path: " + rootDir, ex);
        }
        return rootDir;
    }

    private void scanDir(File dir, List<Pattern> includes) {
        if (!dir.canRead())
            return;
        if (isGlobalExpression(includes)) {
            findFilesThroughMatchingDirectories(dir, includes);
        } else {
            findFileInSpecificLocation(dir, includes);
        }
    }

    private void findFileInSpecificLocation(File dir, List<Pattern> includes) {
        List<Pattern> matchingIncludes = new ArrayList<Pattern>(1);
        for (Pattern include : includes) {
            if (matchingIncludes.isEmpty()) {
                matchingIncludes.add(include);
            } else {
                matchingIncludes.set(0, include);
            }
            process(dir, include.value, matchingIncludes);
        }
    }

    private void findFilesThroughMatchingDirectories(File dir, List<Pattern> includes) {
        for (String fileName : dir.list()) {
            List<Pattern> matchingIncludes = new ArrayList<>(includes.size());
            for (Pattern include : includes) {
                if (include.matches(fileName)) {
                    matchingIncludes.add(include);
                }
            }
            if (matchingIncludes.isEmpty()) {
                continue;
            }
            process(dir, fileName, matchingIncludes);
        }
    }

    private void process(File dir, String fileName, List<Pattern> matchingIncludes) {
        // Increment patterns that need to move to the next token.
        boolean isFinalMatch = false;
        List<Pattern> incrementedPatterns = new ArrayList<Pattern>();
        for (Iterator<Pattern> iter = matchingIncludes.iterator(); iter.hasNext(); ) {
            Pattern include = iter.next();
            if (include.incr(fileName)) {
                incrementedPatterns.add(include);
                if (include.isExhausted()) {
                    iter.remove();
                }
            }
            if (include.wasFinalMatch()) {
                isFinalMatch = true;
            }
        }
        File file = new File(dir, fileName);
        if (isFinalMatch) {
            int length = canonicalRootDir.getPath().length();
            if (!canonicalRootDir.getPath().endsWith(File.separator)) {
                // Lose starting slash.
                length++;
            }
            matches.add(new File(this.rootDirectory, file.getPath().substring(length)));
        }
        if (!matchingIncludes.isEmpty() && file.isDirectory()) {
            scanDir(file, matchingIncludes);
        }
        // Decrement patterns.
        for (Pattern include : incrementedPatterns) {
            include.decr();
        }
    }

    private boolean isGlobalExpression(List<Pattern> includes) {
        boolean scanAll = false;
        for (Pattern include : includes) {
            if (include.value.indexOf('*') != -1 || include.value.indexOf('?') != -1) {
                scanAll = true;
                break;
            }
        }
        return scanAll;
    }

    static class Pattern {

        String value;

        final String[] values;

        private int index;

        Pattern(String pattern) {
            pattern = pattern.replace('\\', '/');
            pattern = pattern.replaceAll("\\*\\*[^/]", "**/*");
            pattern = pattern.replaceAll("[^/]\\*\\*", "*/**");
            values = pattern.split("/");
            value = values[0];
        }

        boolean matches(String fileName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String nextValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean incr(String fileName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void incr() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void decr() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isExhausted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isLast() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean wasFinalMatch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
