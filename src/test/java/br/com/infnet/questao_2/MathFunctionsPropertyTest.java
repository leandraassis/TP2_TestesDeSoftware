package br.com.infnet.questao_2;

import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;

import static org.junit.jupiter.api.Assertions.*;

public class MathFunctionsPropertyTest {
    @Property
    void dobroSempreMaiorOuIgualAoNumero(@ForAll @IntRange(min = 0, max = Integer.MAX_VALUE/2) int number) {
        int resultado = MathFunctions.multiplyByTwo(number);
        assertTrue(resultado >= number);
    }

    @Property
    void dobroDeNumeroParTambemPar(@ForAll int number) {
        Assume.that(number % 2 == 0);
        int resultado = MathFunctions.multiplyByTwo(number);
        assertEquals(0, resultado % 2);
    }
}
