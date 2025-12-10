package br.infnet.at.ex2;

import java.util.Arrays;

public class MathFunctions {

    // Dependência injetada (pode ser null se não usada, ou obrigatória)
    private final MathLogger logger;

    // Construtor para injeção de dependência
    public MathFunctions(MathLogger logger) {
        this.logger = logger;
    }

    public int multiplyByTwo(int number) {
        if (logger != null) logger.log("Multiply", new int[]{number});
        return number * 2;
    }

    public int[] generateMultiplicationTable(int number, int limit) {
        int[] result = new int[limit];
        for (int i = 0; i < limit; i++) {
            result[i] = number * (i + 1);
        }
        return result;
    }

    public boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public double calculateAverage(int[] numbers) {
        if (numbers == null || numbers.length == 0) throw new IllegalArgumentException("Array cannot be null or empty.");

        // Uso de stream para calcular média em Java
        return Arrays.stream(numbers).average().orElse(0.0);
    }
}