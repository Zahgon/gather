/**
 * gather: SQL queries for Java collections
 * Copyright (c) 2017, Sandeep Gupta
 *
 * https://sangupta.com/projects/gather
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * 		http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.sangupta.gather;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Utility functions for the Gather library.
 *
 * @author sangupta
 *
 * @since 1.0.0
 */
abstract class GatherUtils {

    final static Map<String, Pattern> COMPILED_PATTERNS = new HashMap<>();

    final static Object[] NUMBER_TYPES = new Object[] { Integer.class, Long.class, Byte.class, Short.class, Float.class, Double.class, AtomicLong.class, AtomicInteger.class };

    static boolean contains(char[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(boolean[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(byte[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(byte[] array, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(short[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(short[] array, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(int[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(int[] array, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(long[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(long[] array, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(float[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(float[] array, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(double[] array, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(double[] array, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean contains(Object[] array, Object valueToCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean wildcardMatch(final String string, final String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean regexMatch(String value, Pattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean regexMatch(String value, String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumberType(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Number asNumber(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(boolean[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(char[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(byte[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(short[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(int[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(long[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(float[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(double[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(Object[] array, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsAllOrAny(Collection<?> collection, Object value, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compareNumbers(Number fieldValue, Number requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
