package school.sptech;

public class Media {
    Double media(Double[] a){
        Double soma = 0.0;
        Double media ;

        for (int i = 0; i < a.length; i++) {
            soma += a[i];
        }
        media = soma / a.length;
        return media;
    }
}
