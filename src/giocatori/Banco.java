// File: giocatori/Banco.java
package giocatori;

/**
 * Classe che rappresenta il Banco (dealer/croupier).
 * ESTENDE la classe Giocatore (ereditarieta').
 *
 * Il banco ha una logica automatica: deve pescare finche'
 * il suo punteggio e' inferiore a 17.
 */
public class Banco extends Giocatore {

    // Soglia minima sotto la quale il banco deve pescare
    private static final int SOGLIA_BANCO = 17;

    /**
     * Costruttore: crea il banco.
     * Chiama il costruttore della classe padre con il nome "Banco".
     */
    public Banco() {
        super("Banco");
    }

    /**
     * Controlla se il banco deve pescare un'altra carta.
     * Il banco deve pescare se il suo punteggio e' inferiore a 17.
     *
     * @return true se il banco deve pescare
     */
    public boolean devePescare() {
        if (valoreMano() < SOGLIA_BANCO) {
            return true;
        }
        return false;
    }

    /**
     * Mostra la mano del banco con la prima carta coperta.
     * Viene usato durante il turno del giocatore, quando
     * la seconda carta del banco non e' ancora visibile.
     */
    public void mostraManoConCartaCoperta() {
        System.out.println("Carte del Banco:");
        if (manoCarte.size() > 0) {
            System.out.println("  " + manoCarte.get(0).toString());
        }
        // Le altre carte sono coperte
        for (int i = 1; i < manoCarte.size(); i++) {
            System.out.println("  [Carta coperta]");
        }
        System.out.println();
    }
}