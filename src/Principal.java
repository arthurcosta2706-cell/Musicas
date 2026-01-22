import calculos.Calculadora;
import modelos.Audio;

public class Principal {
     public static void main(String[] args) {
         Audio novaMusica = new Audio();
         novaMusica.setTitulo("Fatos Reais 2 ");
         novaMusica.setAutor("Mc Ig e Mc Kevin");
         novaMusica.setTotalReproducoes(100000);
         novaMusica.setDuracao(3.39);
         novaMusica.setTotalReproducoes(4_500_000);
         novaMusica.setCurtidas(76_000);


         novaMusica.metadados();
         double taxa = Calculadora.taxaDeAceitacao(novaMusica);
         System.out.println("Taxa de aceitação: " + ( taxa * 100) + "%");

     }
}
