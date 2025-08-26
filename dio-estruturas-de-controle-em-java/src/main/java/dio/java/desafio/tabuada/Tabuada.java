package dio.java.desafio.tabuada;

import java.util.Scanner;

public class Tabuada {
    private final Scanner scanner = new Scanner(System.in);

    public void calculoTabuada(int numeroMultiplicado, int totalDeMultiplicacoes) {
        for (int i = totalDeMultiplicacoes; i > 0; i--) {
            // System.out.printf(numeroMultiplicado + " X " + i + "=" + numeroMultiplicado * i);
            System.out.println(impressaoResultadoTabuada(10, totalDeMultiplicacoes));
        }

    }

    public int impressaoResultadoTabuada(int numeroMultiplicado, int totalDeMultiplicacoes) {
        return numeroMultiplicado * totalDeMultiplicacoes;
    }


}
