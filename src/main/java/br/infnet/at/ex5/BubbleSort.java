package br.infnet.at.ex5;

public class BubbleSort {

    public <T extends Comparable<T>> T[] sort(T[] array) {
        if (array == null) {
            return null; // Decisão 1: Array nulo
        }

        int n = array.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                // Decisão 2: Comparação
                if (array[j].compareTo(array[j + 1]) > 0) {
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            // Otimização: Se não houve troca, já está ordenado
            if (!swapped) {
                break;
            }
        }
        return array;
    }
}