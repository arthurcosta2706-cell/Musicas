package modelos;

import classificacao.Classificavel;

public class Audio implements Classificavel {
    private String titulo;
    private double duracao;
    private long totalReproducoes;
    private int curtidas;
    private int classificacao;
    private String autor;



     public void metadados (){
         System.out.println("Musica : " +getTitulo());
         System.out.println("Autor : " +getAutor());
         System.out.println("Tempo de Duracao : " +getDuracao()+ "Minutos" );
         System.out.println("Numero de Reproducoes : " +getTotalReproducoes());
         System.out.println("Numero de Curtidas : " +getCurtidas());

     }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public long getTotalReproducoes() {
        return totalReproducoes;
    }

    public void setTotalReproducoes(long totalReproducoes) {
        this.totalReproducoes = totalReproducoes;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


@Override
    public int getClassificacao() {
        if (totalReproducoes >= 100000){
            return 4;
        } else {
            return 2;
        }

    }

    public void setClassificacao(int classificacao) {
        this.classificacao = classificacao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }
}
