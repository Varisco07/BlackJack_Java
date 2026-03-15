// File: giocatori/Giocatore.java
package giocatori;

import modello.Carta;
import java.util.ArrayList;

/**
 * Classe base che rappresenta un giocatore generico di Blackjack.
 * Questa classe viene ESTESA da GiocatoreUmano e Banco (ereditarieta').
 *
 * Contiene le funzionalita' comuni a tutti i giocatori:
 * - avere un nome
 * - avere una mano di carte
 * - calcolare il valore della mano
 * - aggiungere carte alla mano
 */
public class Giocatore {

    // Nome del giocatore
    protected String nome;

    // La mano del giocatore (le carte che ha in mano)
    protected ArrayList<Carta> manoCarte;

    /**
     * Costruttore: crea un giocatore con il nome specificato.
     *
     * @param nome il nome del giocatore
     */
    public Giocatore(String nome) {
        this.nome = nome;
        this.manoCarte = new ArrayList<Carta>();
    }

    /**
     * Restituisce il nome del giocatore.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Aggiunge una carta alla mano del giocatore.
     *
     * @param carta la carta da aggiungere
     */
    public void aggiungiCarta(Carta carta) {
        manoCarte.add(carta);
    }

    /**
     * Svuota la mano del giocatore.
     * Viene chiamato all'inizio di ogni nuova mano.
     */
    public void svuotaMano() {
        manoCarte.clear();
    }

    /**
     * Calcola il valore totale della mano.
     * Gestisce il caso speciale dell'Asso:
     * - L'Asso vale 11, ma se il totale supera 21,
     *   ogni Asso viene ridotto a 1 fino a che il totale
     *   non scende sotto o uguale a 21.
     *
     * @return il valore totale della mano
     */
    public int valoreMano() {
        int totale = 0;
        int numeroAssi = 0;

        // Prima sommiamo tutti i valori
        for (int i = 0; i < manoCarte.size(); i++) {
            Carta cartaCorrente = manoCarte.get(i);
            totale = totale + cartaCorrente.getValore();

            // Contiamo quanti Assi ci sono
            if (cartaCorrente.isAsso()) {
                numeroAssi = numeroAssi + 1;
            }
        }

        // Se abbiamo sballato (totale > 21) e abbiamo degli Assi,
        // riduciamo il valore di ogni Asso da 11 a 1 (sottraiamo 10)
        while (totale > 21 && numeroAssi > 0) {
            totale = totale - 10;
            numeroAssi = numeroAssi - 1;
        }

        return totale;
    }

    /**
     * Controlla se il giocatore ha sballato (superato 21).
     *
     * @return true se il valore della mano supera 21
     */
    public boolean haSballato() {
        if (valoreMano() > 21) {
            return true;
        }
        return false;
    }

    /**
     * Controlla se il giocatore ha un Blackjack naturale
     * (21 punti con sole 2 carte: Asso + carta da 10).
     *
     * @return true se ha un Blackjack naturale
     */
    public boolean haBlackjack() {
        if (manoCarte.size() == 2 && valoreMano() == 21) {
            return true;
        }
        return false;
    }

    /**
     * Restituisce il numero di carte nella mano.
     */
    public int numeroCarte() {
        return manoCarte.size();
    }

    /**
     * Restituisce la carta in una posizione specifica della mano.
     *
     * @param indice la posizione della carta (partendo da 0)
     * @return la carta nella posizione indicata
     */
    public Carta getCarta(int indice) {
        return manoCarte.get(indice);
    }

    /**
     * Stampa tutte le carte della mano con il punteggio totale.
     */
    public void mostraMano() {
        System.out.println("Carte di " + nome + ":");
        for (int i = 0; i < manoCarte.size(); i++) {
            System.out.println("  " + manoCarte.get(i).toString());
        }
        System.out.println("  Punteggio: " + valoreMano());
        System.out.println();
    }
}