package edu.wix1002.test;

import edu.wix1002.impl.Exercise05Impl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/*
 *
 */
class Exercise05Test {

    @Nested
    @DisplayName("Sorting (Bubble Sort)")
    class SortingTests {

        static Stream<Arguments> ascCases() {
            return Stream.of(
                Arguments.of(new int[]{5, 7, 9, 0, 1, 2}, new int[]{0, 1, 2, 5, 7, 9}),
                Arguments.of(new int[]{2, 2, 1}, new int[]{1, 2, 2}),
                Arguments.of(new int[]{}, new int[]{}),
                Arguments.of(new int[]{1}, new int[]{1}),
                Arguments.of(new int[]{-3, 0, -1}, new int[]{-3, -1, 0})
            );
        }

        static Stream<Arguments> descCases() {
            return Stream.of(
                Arguments.of(new int[]{5, 7, 9, 0, 1, 2}, new int[]{9, 7, 5, 2, 1, 0}),
                Arguments.of(new int[]{2, 2, 1}, new int[]{2, 2, 1}),
                Arguments.of(new int[]{}, new int[]{}),
                Arguments.of(new int[]{1}, new int[]{1}),
                Arguments.of(new int[]{-3, 0, -1}, new int[]{0, -1, -3})
            );
        }

        @ParameterizedTest(name = "asc #{index}")
        @MethodSource("ascCases")
        @DisplayName("bubbleSorAscending")
        void bubbleSortAscending_returnsSortedCopy(int[] input, int[] expected) {
            int[] result = Exercise05Impl.bubbleSortAscending(input);
            assertThat(result).containsExactly(expected);
            if (input.length > 1) {
                assertThat(result).isNotSameAs(input);
            }
        }

        @ParameterizedTest(name = "desc #{index}")
        @MethodSource("descCases")
        @DisplayName("bubbleSortDescending")
        void bubbleSortDescending_returnsSortedCopy(int[] input, int[] expected) {
            int[] result = Exercise05Impl.bubbleSortDescending(input);
            assertThat(result).containsExactly(expected);
            if (input.length > 1) {
                assertThat(result).isNotSameAs(input);
            }
        }
    }

    @Nested
    @DisplayName("Searching")
    class SearchingTests {

        static Stream<Arguments> linearCases() {
            return Stream.of(
                Arguments.of(new int[]{0, 1, 2, 5, 7, 9}, 5, 3),
                Arguments.of(new int[]{0, 1, 2, 5, 7, 9}, 9, 5),
                Arguments.of(new int[]{0, 1, 2, 5, 7, 9}, -1, -1),
                Arguments.of(new int[]{1, 2, 2, 2, 3}, 2, 1),
                Arguments.of(new int[]{}, 42, -1)
            );
        }

        static Stream<Arguments> binaryCases() {
            return Stream.of(
                Arguments.of(new int[]{5, 2, 1, 0, 7, 9}, 5, 3),
                Arguments.of(new int[]{0, 1, 2, 5, 7, 9}, 0, 0),
                Arguments.of(new int[]{5, 2, 1, 0, 7, 9}, 9, 5),
                Arguments.of(new int[]{0, 1, 2, 5, 7, 9}, 8, -1),
                Arguments.of(new int[]{}, 1, -1)
            );
        }

        @ParameterizedTest(name = "linear #{index}")
        @MethodSource("linearCases")
        @DisplayName("linearSearch")
        void linearSearch_findsFirstIndexOrMinusOne(int[] input, int target, int expected) {
            int index = Exercise05Impl.linearSearch(input, target);
            assertThat(index).isEqualTo(expected);
        }

        @ParameterizedTest(name = "binary #{index}")
        @MethodSource("binaryCases")
        @DisplayName("binarySearch")
        void binarySearchAscending_onSortedInput(int[] sorted, int target, int expected) {
            int index = Exercise05Impl.binarySearchAscending(sorted, target);
            assertThat(index).isEqualTo(expected);
        }
    }
}
