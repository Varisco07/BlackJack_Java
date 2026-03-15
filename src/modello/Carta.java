// File: modello/Carta.java
package modello;

/**
 * Classe che rappresenta una singola carta da gioco.
 * Ogni carta ha un seme (Cuori, Quadri, Fiori, Picche)
 * e un valore (Asso, 2, 3, ... 10, Jack, Queen, King).
 */
public class Carta {

    // Attributi privati della carta
    private String seme;    // Es: "Cuori", "Quadri", "Fiori", "Picche"
    private String nome;    // Es: "Asso", "2", "Jack", "Queen", ecc.
    private int valore;     // Valore numerico della carta (Asso = 11 inizialmente)

    /**
     * Costruttore della carta.
     *
     * @param seme   il seme della carta
     * @param nome   il nome della carta (es: "Asso", "7", "King")
     * @param valore il valore numerico della carta
     */
    public Carta(String seme, String nome, int valore) {
        this.seme = seme;
        this.nome = nome;
        this.valore = valore;
    }

    // --- Metodi getter ---

    /**
     * Restituisce il seme della carta.
     */
    public String getSeme() {
        return seme;
    }

    /**
     * Restituisce il nome della carta.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce il valore numerico della carta.
     */
    public int getValore() {
        return valore;
    }

    /**
     * Controlla se questa carta e' un Asso.
     * Serve per gestire il valore speciale dell'Asso (1 o 11).
     *
     * @return true se la carta e' un Asso, false altrimenti
     */
    public boolean isAsso() {
        if (nome.equals("Asso")) {
            return true;
        }
        return false;
    }

    /**
     * Restituisce una rappresentazione testuale compatta della carta.
     * Esempio: "3♥", "K♣"
     */
    public String toString() {
        String simboloSeme;
        if (seme.equals("Cuori")) {
            simboloSeme = "♥";
        } else if (seme.equals("Quadri")) {
            simboloSeme = "♦";
        } else if (seme.equals("Fiori")) {
            simboloSeme = "♣";
        } else if (seme.equals("Picche")) {
            simboloSeme = "♠";
        } else {
            simboloSeme = "?";
        }

        return nome + simboloSeme;
    }
}