package school.sptech;


import java.util.Arrays;

public class Vetores {
    public static void main(String[] args) {
        Integer a = 15;
        Integer[]vetor = new Integer[a];

        Integer qtdNotas = 3;
        Double[] notas = new Double[qtdNotas];

        notas[0] = 6.0;
        notas[1] = 10.0;
        notas[2] = 8.5;

        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Indice %d - %.2f\n", i, notas[i]);
        }

        for (int i = 0; i <= vetor.length-1; i++) {
            vetor[i] = i+1;
        }

        for (Integer i : vetor) {
            System.out.println(i);
        }

        String[] frutas = new String[] { "Morango", "Abacaxi", "Goiaba" };


        //Exemplo matriz
        int[][] matriz = new int[10][10];

        System.out.println(Arrays.toString(notas));
    }
}
