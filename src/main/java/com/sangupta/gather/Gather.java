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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Gather is the main query class that a callee deals with. Once the query is
 * built up they can fire it on a collection of objects. For example,
 * <code>Gather query = Gather.where("name").is("sangupta").and("age").lessThan(40);</code>
 * is a valid query to be fired on a collection of objects.
 *
 * @author sangupta
 *
 * @since 1.0.0
 */
public class Gather {

    /**
     * List of all {@link GatherCriteria} added to this query
     */
    final List<GatherCriteria> criteria = new ArrayList<>();

    /**
     * The field name over which the query clause will fire
     */
    private String key;

    /**
     * The default sibling join method for clauses
     */
    private GatherSiblingJoin siblingJoin = GatherSiblingJoin.OR;

    /**
     * Is inverse (read NOT) mode on?
     */
    private boolean inverse = false;

    // ***************************************
    // STATIC METHODS FOLLOW
    // ***************************************
    /**
     * Start a WHERE clause
     *
     * @param name
     *            the name of the WHERE property
     *
     * @return this very {@link Gather} instance
     */
    public static Gather where(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a WHERE clause to see if the property exists
     *
     * @param name
     *            the name of the property
     *
     * @return this very {@link Gather} instance
     */
    public static Gather hasProperty(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ***************************************
    // AGGREGATION METHODS FOLLOW
    // ***************************************
    public static <T> void aggregate(Collection<T> collection, String key, GatherAggregator aggregator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void aggregate(Object[] array, String key, GatherAggregator aggregator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find unique values for the given key from collection of objects
     *
     * @param collection
     *            the collection of objects
     *
     * @param key
     *            the key being looked for
     *
     * @return {@link Set} of unique objects, as <code>Set&lt;Object></code>
     */
    public static <T> Set<Object> unique(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find unique values for the given key from array of objects
     *
     * @param collection
     *            the collection of objects
     *
     * @param key
     *            the key being looked for
     *
     * @return {@link Set} of unique objects, as <code>Set&lt;Object></code>
     */
    public static <T> Set<Object> unique(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number count(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number count(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number sumAsLong(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number sumAsLong(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number sumAsDouble(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number sumAsDouble(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number minAsLong(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number minAsLong(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number minAsDouble(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number minAsDouble(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number maxAsLong(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number maxAsLong(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number maxAsDouble(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number maxAsDouble(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number averageAsLong(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number averageAsLong(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number averageAsDouble(Collection<T> collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Number averageAsDouble(Object[] collection, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ***************************************
    // PUBLIC INSTANCE METHODS FOLLOW
    // ***************************************
    private Gather(String key) {
        this.key = key;
    }

    public Gather and(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather not() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather or(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value is equivalent to the given value.
     *
     * @param value
     *            the object value to compare against
     *
     * @return this {@link Gather} instance
     */
    public Gather is(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather existsProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather notExistsProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather has(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather hasAll(Collection<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather hasAll(Object[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather hasAny(Collection<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather hasAny(Object[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value is <code>null</code>.
     *
     * @return this {@link Gather} instance
     */
    public Gather isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value is <code>null</code>.
     *
     * @return this {@link Gather} instance
     */
    public Gather isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather in(Collection<?> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather in(Object[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value equals to the given value ignoring case.
     *
     * @param value
     *            {@link String} value to compare against
     *
     * @return this {@link Gather} instance
     */
    public Gather isIgnoreCase(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value matches the given value as a wildcard
     * pattern.
     *
     * @param pattern
     *            <code>wildcard</code> pattern to compare against
     *
     * @return this {@link Gather} instance
     */
    public Gather like(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value matches the given value as a
     * regular-expression match.
     *
     * @param pattern
     *            <code>regex</code> pattern to compare against
     *
     * @return this {@link Gather} instance
     */
    public Gather regex(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the attribute value matches the given value as a
     * regular-expression match.
     *
     * @param pattern
     *            regex {@link Pattern} to compare against
     *
     * @return this {@link Gather} instance
     */
    public Gather regex(Pattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather greaterThan(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather greaterThanOrEquals(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather lessThan(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gather lessThanOrEquals(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Count the number of objects that match the given criteria in the given
     * collection.
     *
     * @param collection
     *            the {@link Collection} to count items in
     *
     * @return the number of items that matched the criteria
     */
    public <T> int count(Collection<T> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> int count(Object[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Execute the query over the given collection of objects.
     *
     * @param collection
     *            the collection to run {@link Gather} query against
     *
     * @return the results, if any, found after running the query
     */
    public <T> List<T> find(Collection<T> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> find(Collection<T> collection, int numResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> find(Collection<T> collection, int numResults, int skipCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T findOne(Collection<T> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T findOne(Collection<T> collection, int skipCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ***************************************
    // INTERNAL INSTANCE METHODS FOLLOW
    // ***************************************
    Gather fluent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
