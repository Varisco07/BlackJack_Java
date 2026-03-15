// File: giocatori/GiocatoreUmano.java
package giocatori;

/**
 * Classe che rappresenta il giocatore umano.
 * ESTENDE la classe Giocatore (ereditarieta').
 *
 * Aggiunge la gestione dei crediti (soldi) e delle statistiche
 * rispetto alla classe base Giocatore.
 */
public class GiocatoreUmano extends Giocatore {

    // Crediti attuali del giocatore
    private int creditiAttuali;

    // Statistiche: mani vinte e perse
    private int maniVinte;
    private int maniPerse;
    private int maniPareggiate;

    // Statistiche: crediti totali vinti e persi
    private int totaleCreditiVinti;
    private int totaleCreditiPersi;

    /**
     * Costruttore: crea un giocatore umano con nome e crediti iniziali.
     * Chiama il costruttore della classe padre (Giocatore) con super().
     *
     * @param nome            il nome del giocatore
     * @param creditiIniziali i crediti con cui il giocatore inizia
     */
    public GiocatoreUmano(String nome, int creditiIniziali) {
        // Chiamiamo il costruttore della classe padre
        super(nome);

        this.creditiAttuali = creditiIniziali;
        this.maniVinte = 0;
        this.maniPerse = 0;
        this.maniPareggiate = 0;
        this.totaleCreditiVinti = 0;
        this.totaleCreditiPersi = 0;
    }

    // --- Metodi per gestire i crediti ---

    /**
     * Restituisce i crediti attuali del giocatore.
     */
    public int getCreditiAttuali() {
        return creditiAttuali;
    }

    /**
     * Aggiunge crediti al saldo del giocatore (vittoria).
     *
     * @param quantita i crediti da aggiungere
     */
    public void aggiungiCrediti(int quantita) {
        creditiAttuali = creditiAttuali + quantita;
        totaleCreditiVinti = totaleCreditiVinti + quantita;
    }

    /**
     * Rimuove crediti dal saldo del giocatore (sconfitta).
     *
     * @param quantita i crediti da rimuovere
     */
    public void rimuoviCrediti(int quantita) {
        creditiAttuali = creditiAttuali - quantita;
        totaleCreditiPersi = totaleCreditiPersi + quantita;
    }

    /**
     * Controlla se il giocatore ha abbastanza crediti per puntare.
     *
     * @param puntata la puntata che vuole fare
     * @return true se ha abbastanza crediti
     */
    public boolean puoPuntare(int puntata) {
        if (puntata > 0 && puntata <= creditiAttuali) {
            return true;
        }
        return false;
    }

    /**
     * Controlla se il giocatore ha finito i crediti.
     *
     * @return true se i crediti sono zero o meno
     */
    public boolean haFinitoCrediti() {
        if (creditiAttuali <= 0) {
            return true;
        }
        return false;
    }

    // --- Metodi per gestire le statistiche ---

    /**
     * Registra una mano vinta.
     */
    public void registraVittoria() {
        maniVinte = maniVinte + 1;
    }

    /**
     * Registra una mano persa.
     */
    public void registraSconfitta() {
        maniPerse = maniPerse + 1;
    }

    /**
     * Registra una mano pareggiata.
     */
    public void registraPareggio() {
        maniPareggiate = maniPareggiate + 1;
    }

    /**
     * Calcola il numero totale di mani giocate.
     */
    public int maniGiocate() {
        return maniVinte + maniPerse + maniPareggiate;
    }

    /**
     * Stampa le statistiche complete della partita.
     */
    public void stampaStatistiche() {
        int totaliGiocate = maniGiocate();

        // Calcoliamo le percentuali (evitiamo divisione per zero)
        int percentualeVittoria = 0;
        int percentualeSconfitta = 0;

        if (totaliGiocate > 0) {
            percentualeVittoria = (maniVinte * 100) / totaliGiocate;
            percentualeSconfitta = (maniPerse * 100) / totaliGiocate;
        }

        System.out.println();
        System.out.println("==============================================");
        System.out.println("       STATISTICHE DELLA PARTITA");
        System.out.println("==============================================");
        System.out.println();
        System.out.println("  Mani giocate:    " + totaliGiocate);
        System.out.println("  Mani vinte:      " + maniVinte);
        System.out.println("  Mani perse:      " + maniPerse);
        System.out.println("  Mani pareggiate: " + maniPareggiate);
        System.out.println();
        System.out.println("  Percentuale di vittoria:  " + percentualeVittoria + " %");
        System.out.println("  Percentuale di sconfitta: " + percentualeSconfitta + " %");
        System.out.println();
        System.out.println("  Totale crediti vinti: " + totaleCreditiVinti);
        System.out.println("  Totale crediti persi: " + totaleCreditiPersi);
        System.out.println("  Saldo attuale:        " + creditiAttuali);
        System.out.println();
        System.out.println("==============================================");
    }
}