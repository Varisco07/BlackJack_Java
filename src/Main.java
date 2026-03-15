// File: Main.java
// Package principale (radice del progetto)


// Importiamo la classe Blackjack dal sotto-package "gioco"
import gioco.Blackjack;

/**
 * Classe principale che avvia il programma.
 * Contiene il metodo main, punto di ingresso dell'applicazione.
 */
public class Main {

    public static void main(String[] args) {
        // Creiamo un oggetto del gioco Blackjack
        Blackjack partita = new Blackjack();

        // Avviamo il gioco
        partita.avviaGioco();
    }
}