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
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Collection of Java Reflection methods that are used within {@link Gather}
 * framework.
 *
 * @author sangupta
 *
 * @since 1.0.0
 */
abstract class GatherReflect {

    static final Map<Class<?>, Map<String, Field>> CLASS_FIELD_KEY_CACHE = new HashMap<>();

    static class FieldAndInstance {

        final Field field;

        final Object instance;

        FieldAndInstance(Field field, Object instance) {
            this.field = field;
            this.instance = instance;
        }
    }

    static <T> FieldAndInstance getFieldAndInstance(T item, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Field getField(T item, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Field> getAllFields(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void populateAllFields(Class<?> clazz, List<Field> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
