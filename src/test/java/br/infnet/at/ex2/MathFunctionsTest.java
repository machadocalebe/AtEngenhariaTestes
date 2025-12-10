package br.infnet.at.ex2;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*; // <--- ESTE IMPORT ERA O QUE FALTAVA
import java.util.Arrays;
import static org.assertj.core.api.Assertions.assertThat;

class MathFunctionsTest {

    // Instância com logger nulo, pois estamos testando apenas a lógica matemática
    private final MathFunctions math = new MathFunctions(null);

    @Property
    void multiplyByTwoResultIsAlwaysEven(@ForAll int number) {
        int result = math.multiplyByTwo(number);
        assertThat(result % 2).isZero();
    }

    @Property
    void generateMultiplicationTableElementsAreMultiples(
            // LIMITAMOS O NÚMERO PARA EVITAR ESTOURO DE INTEIRO (OVERFLOW)
            // O máximo de int é ~2 bilhões. Se multiplicarmos por 100,
            // o número original não pode passar de ~21 milhões.
            @ForAll @IntRange(min = -20000000, max = 20000000) int number,

            @ForAll @IntRange(min=1, max=100) int limit
    ) {
        int[] table = math.generateMultiplicationTable(number, limit);

        assertThat(table).hasSize(limit);
        for (int val : table) {
            if (number != 0) {
                assertThat(val % number).isZero();
            } else {
                assertThat(val).isZero();
            }
        }
    }

    @Property
    void isPrimeValidatesDivisors(@ForAll int number) {
        boolean isPrime = math.isPrime(number);

        if (isPrime) {
            // Se for primo, deve ser maior que 1
            assertThat(number).isGreaterThan(1);
            // E não deve ser divisível por nada entre 2 e raiz de N
            for (int i = 2; i <= Math.sqrt(number); i++) {
                assertThat(number % i).isNotZero();
            }
        }
    }

    @Property
    void calculateAverageIsBounded(@ForAll @Size(min=1) int[] numbers) { // Agora vai funcionar
        double avg = math.calculateAverage(numbers);

        int min = Arrays.stream(numbers).min().getAsInt();
        int max = Arrays.stream(numbers).max().getAsInt();

        assertThat(avg).isGreaterThanOrEqualTo(min);
        assertThat(avg).isLessThanOrEqualTo(max);
    }
}