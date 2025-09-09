package com.arquitetura.arquiteturaspring.montadora;

public class Chave {

    private Montadora montadora;
    private String tipo;

    //para criar os getter and setter Alt + insert ou botão direito do mouse e generete

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
