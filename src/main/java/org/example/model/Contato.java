package org.example.model;

public class Contato {
    private String nome;
    private String comentario;
    private boolean interesseAWS;
    private String receberNovidades;

    public Contato(String nome, String comentario, boolean interesseAWS, String receberNovidades) {
        this.nome = nome;
        this.comentario = comentario;
        this.interesseAWS = interesseAWS;
        this.receberNovidades = receberNovidades;
    }

    @Override
    public String toString() {
        return String.format("""
                Nome: %s
                Comentário: %s
                Interesse em AWS: %s
                Deseja receber novidades? %s
                """, nome, comentario, interesseAWS ? "Sim" : "Não", receberNovidades);
    }
}
