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

import java.util.HashSet;
import java.util.Set;

/**
 * @author sangupta
 *
 * @since 1.0.0
 */
public interface GatherAggregator {

    public void aggregate(int index, Object value);

    public Number getResult(int counted);

    // ***************************************
    // DEFAULT IMPLEMENTATIONS FOLLOW
    // ***************************************
    static class UniqueAggregator implements GatherAggregator {

        final Set<Object> set = new HashSet<>();

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Set<Object> getUniqueSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class CountingAggregator implements GatherAggregator {

        int count = 0;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DoubleMinAggregator implements GatherAggregator {

        double result = Double.MAX_VALUE;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DoubleSumAggregator implements GatherAggregator {

        double result = 0;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DoubleAverageAggregator implements GatherAggregator {

        double result = 0;

        int count = 0;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DoubleMaxAggregator implements GatherAggregator {

        double result = Double.MIN_VALUE;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LongMinAggregator implements GatherAggregator {

        long result = Long.MAX_VALUE;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LongMaxAggregator implements GatherAggregator {

        long result = Long.MIN_VALUE;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LongSumAggregator implements GatherAggregator {

        long result = 0;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LongAverageAggregator implements GatherAggregator {

        long result = 0;

        int count = 0;

        @Override
        public void aggregate(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @param counted the parameter value is not used and ignored
         */
        @Override
        public Number getResult(int counted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
