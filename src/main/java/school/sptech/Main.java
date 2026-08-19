package school.sptech;

public class Main {
    public static void main(String[] args) {
        Auxiliar auxiliar = new Auxiliar();
        auxiliar.dizerBoaTarde();

        Double a = 5.0;
        Double b = 6.0;

        String nome = "Icaro";

        auxiliar.dizerBoaTarde(nome);

        Calculadora calc = new Calculadora();

        System.out.println(calc.somar(7,4));

        Double[] vetor = new Double[] {9.5, 7.2, 4.2};

        Media media = new Media();

        System.out.println(media.media(vetor));



    }
}
