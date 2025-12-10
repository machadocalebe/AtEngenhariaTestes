package br.infnet.at.ex5;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class BubbleSortTest {

    private final BubbleSort bubbleSort = new BubbleSort();

    @Test
    void testSortIntegerArray() {
        Integer[] input = {4, 1, 3, 9, 7};
        Integer[] expected = {1, 3, 4, 7, 9};

        assertThat(bubbleSort.sort(input)).isEqualTo(expected);
    }

    @Test
    void testAlreadySortedArray() {
        // Cobre a ramificação "if (!swapped) break"
        Integer[] input = {1, 2, 3, 4, 5};
        assertThat(bubbleSort.sort(input)).isEqualTo(input);
    }

    @Test
    void testEmptyArray() {
        Integer[] input = {};
        assertThat(bubbleSort.sort(input)).isEmpty();
    }

    @Test
    void testNullArray() {
        // Cobre a ramificação "if (array == null)"
        assertThat(bubbleSort.sort((Integer[]) null)).isNull();
    }
}