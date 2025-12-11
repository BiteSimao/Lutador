package org.example;
@SuppressWarnings("all")

public class Combate {
    public static void main(String[] args) {
        Lutador l[] = new Lutador[4];
        l[0] = new Lutador("Jean", "Brasil", 28, 1.81, 115, 3, 33, 7);
        l[1] = new Lutador("Silvano", "Brasil", 17, 1.74, 67, 2, 7, 4);
        l[2] = new Lutador("Simão", "Brasil", 17, 1.78, 72, 44, 3, 6);
        l[3] = new Lutador("Paku", "Brasil", 17, 1.64, 60, 100, 0, 69);
    /*
        l[0].status();
        l[1].status();
        l[2].status();
        l[3].status();



        Lutador l1 = new Lutador("Silvano", "Brasil", 17, 1.74, 67, 2, 7, 4);
        Lutador l2 = new Lutador("Silvano", "Brasil", 17, 1.74, 67, 2, 7, 4);
    */
        Luta ufc = new Luta();
        ufc.marcarLuta(l[1], l[3]);
        ufc.lutar();
    }
}