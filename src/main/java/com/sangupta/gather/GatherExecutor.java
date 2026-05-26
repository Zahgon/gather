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

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import com.sangupta.gather.GatherReflect.FieldAndInstance;

/**
 * The query executor that takes a {@link Gather} query and fires it against a given
 * collection of objects.
 *
 * @author sangupta
 *
 * @since 1.0.0
 */
abstract class GatherExecutor {

    /**
     * Run the given aggregator on the collection over the given key.
     *
     * @param collection
     *            Object collection to run aggregation on
     *
     * @param key
     *            the key to fire aggregation on
     *
     * @param aggregator
     *            the {@link GatherAggregator} to use
     *
     * @return the result of the {@link GatherAggregator} as a {@link Number}
     */
    static <T> Number aggregate(Collection<T> collection, String key, GatherAggregator aggregator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Run the given aggregator on the collection as array over the given key.
     *
     * @param array
     *            Object collection as array to run aggregation on
     *
     * @param key
     *            the key to fire aggregation on
     *
     * @param aggregator
     *            the {@link GatherAggregator} to use
     *
     * @return the result of the {@link GatherAggregator} as a {@link Number}
     */
    static <T> Number aggregate(Object[] array, String key, GatherAggregator aggregator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Run the {@link GatherAggregator} over a single item from the collection.
     *
     * @param item
     *            A single item from a collection over which we fire the aggregator
     *
     * @param key
     *            the key to fire aggregator on
     *
     * @param aggregator
     *            the {@link GatherAggregator} to use
     *
     * @param found
     *            total number of items that have been found till now
     *
     * @return an integer giving total number of items found. An item is called
     *         found if there exists an attribute on the object for the given key
     */
    static <T> int aggregateOnItem(T item, String key, GatherAggregator aggregator, int found) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Count total number of objects that match the given {@link Gather} query.
     *
     * @param collection
     *            collection of objects to fire query upon
     *
     * @param gather
     *            the {@link Gather} query to fire
     *
     * @return number of objects that matched the query
     */
    static <T> int count(final Collection<T> collection, final Gather gather) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Count total number of objects that match the given {@link Gather} query.
     *
     * @param array
     *            array of objects to fire query upon
     *
     * @param gather
     *            the {@link Gather} query to fire
     *
     * @return number of objects that matched the query
     */
    static <T> int count(final T[] array, final Gather gather) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> List<T> getResults(final Collection<T> collection, final Gather gather, final int numResults, final int skipCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The method never returns a <code>null</code>.
     *
     * @param collection
     * @param gather
     * @param numResults
     * @param skipCount
     * @param countMode
     * @return
     */
    static <T> ResultsOrCount<T> getResultsInternal(final Collection<T> collection, final Gather gather, final int numResults, final int skipCount, final boolean countMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The method never returns a <code>null</code>.
     *
     * @param collection
     * @param gather
     * @param numResults
     * @param skipCount
     * @param countMode
     * @return
     */
    static <T> ResultsOrCount<T> getResultsInternal(final T[] collection, final Gather gather, final int numResults, final int skipCount, final boolean countMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> boolean matches(T item, Gather gather) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param item an always non-null object
     *
     * @param criteria
     * @param classOfT
     * @return
     */
    static <T> boolean matchCriteria(T item, GatherCriteria criteria) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean valueMatchesCriteria(Object fieldValue, GatherOperation operation, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleCollectionHasAnyValue(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleCollectionHasAllValues(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleCollectionHasAllOrAnyValues(Object fieldValue, Object requiredValue, boolean usingAllClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the given collection or array has the value provided.
     *
     * @param fieldValue
     * @param requiredValue
     * @return
     */
    static boolean handleCollectionHasValue(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handle wildcard match between field and the value.
     *
     * @param fieldValue
     * @param requiredValue
     * @return
     */
    static boolean handleWildcardMatch(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleRegexMatch(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleLessThan(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleGreaterThan(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleLessThanOrEquals(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleGreaterThanOrEquals(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean handleNumericComparison(Object fieldValue, Object requiredValue, GatherNumericComparison compareOperation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test if the field value is one of the values in given required values
     *
     * @param fieldValue
     *            the value of the field being tested
     *
     * @param requiredValue
     *            a group/collection/array of positive values
     *
     * @return <code>true</code> if field value is present in collection,
     *         <code>false</code> otherwise
     */
    static boolean handleValueIn(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test if the field value is <code>null</code> or not.
     *
     * @param fieldValue
     *            the value of the field being tested
     *
     * @param requiredValue
     *            the expected value from query - in this case always
     *            <code>null</code>
     *
     * @return <code>true</code> if field value is <code>null</code>,
     *         <code>false</code> otherwise
     */
    static boolean handleNull(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test if the given objects are equal or not, ignoring the case.
     *
     * @param fieldValue
     *            the value of the field being tested
     *
     * @param requiredValue
     *            the expected value from query
     *
     * @return <code>true</code> if they are equal, <code>false</code> otherwise
     */
    static boolean handleEqualsIgnoreCase(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test if the given objects are equal or not.
     *
     * @param fieldValue
     *            the value of the field being tested
     *
     * @param requiredValue
     *            the expected value from query
     *
     * @return <code>true</code> if they are equal, <code>false</code> otherwise
     */
    static boolean handleEquals(Object fieldValue, Object requiredValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ResultsOrCount<T> {

        final List<T> list = new ArrayList<>();

        int count = 0;

        public void add(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
