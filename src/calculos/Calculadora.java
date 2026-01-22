package calculos;
import modelos.Audio;

public class Calculadora {
    public static double taxaDeAceitacao(Audio audio) {
        if (audio.getTotalReproducoes() == 0) return 0;
        return (double) audio.getCurtidas() / audio.getTotalReproducoes();
    }
}

