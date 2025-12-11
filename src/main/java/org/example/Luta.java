package org.example;

import java.util.Random;

@SuppressWarnings("all")

public class Luta {
    //atributos

    private Lutador desafiado;
    private Lutador desafiante;
    private int round;
    private boolean aprovada;

    //métodos personalizados

    public void marcarLuta(Lutador l1, Lutador l2){
        if (l1.getCategoria().equals(l2.getCategoria()) && l1 != l2) {
            this.aprovada= true;
            this.desafiado = l1;
            this.desafiante = l2;
        } else {
            this.aprovada = false;
            this.desafiado = null;
            this.desafiante = null;
        }
    }
    public void lutar(){
        if(this.aprovada){
            System.out.println("=== DESAFIADO === \n");
            this.getDesafiado().apresentar();
            System.out.println("=== DESAFIANTE === \n");
            this.getDesafiante().apresentar();

            Random aleatorio = new Random();
            int winner = aleatorio.nextInt(3);
        switch (winner) {
            case 0: //empate
                System.out.println("EMPATOU");
                this.desafiado.empatarLuta();
                this.desafiante.empatarLuta();
                break;
            case 1: //desafiado ganhou
                System.out.println("VITÓRIA " + this.desafiado.getNome());
                this.desafiado.ganharLuta();
                this.desafiante.perderLuta();
                break;
            case 2: //desafiante ganhou
                System.out.println("VITÓRIA: " + this.desafiante.getNome());
                this.desafiado.perderLuta();
                this.desafiante.ganharLuta();
                break;
            }
        } else {
            System.out.println("A luta não pode acontecer!");
        }

    }

    //método construtor
/*
    public Luta(Lutador desafiado, Lutador desafiante, int round, boolean aprovada) {
        this.desafiado = desafiado;
        this.desafiante = desafiante;
        this.round = round;
        this.aprovada = aprovada;
    }
    */


    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public int getRound() {
        return round;
    }

    public void setRound(int round) {
        this.round = round;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public void setAprovada(boolean aprovada) {
        this.aprovada = aprovada;
    }
}
