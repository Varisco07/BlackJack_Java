// File: gioco/Blackjack.java
package gioco;

import modello.Carta;
import modello.MazzoCarte;
import giocatori.GiocatoreUmano;
import giocatori.Banco;
import java.util.Scanner;

/**
 * Classe principale che gestisce il flusso del gioco di Blackjack.
 * Coordina il mazzo, il giocatore umano e il banco.
 */
public class Blackjack {

    // Crediti iniziali del giocatore
    private static final int CREDITI_INIZIALI = 1000;

    // Soglia minima di carte nel mazzo prima di ricrearlo
    private static final int SOGLIA_CARTE_MAZZO = 15;

    // Oggetti del gioco
    private MazzoCarte mazzo;
    private GiocatoreUmano giocatore;
    private Banco banco;
    private Scanner tastiera;

    /**
     * Costruttore: inizializza tutti gli elementi del gioco.
     */
    public Blackjack() {
        mazzo = new MazzoCarte();
        giocatore = new GiocatoreUmano("Giocatore", CREDITI_INIZIALI);
        banco = new Banco();
        tastiera = new Scanner(System.in);
    }

    /**
     * Metodo principale che avvia e gestisce l'intero gioco.
     */
    public void avviaGioco() {
        // Mostriamo il benvenuto e le regole
        stampaBenvenuto();
        RegoleGioco.stampaRegole();

        // Chiediamo il nome al giocatore
        System.out.print("Inserisci il tuo nome: ");
        String nomeGiocatore = tastiera.nextLine();

        // Ricreiamo il giocatore con il nome scelto
        giocatore = new GiocatoreUmano(nomeGiocatore, CREDITI_INIZIALI);

        System.out.println();
        System.out.println("Benvenuto " + nomeGiocatore + "!");
        System.out.println("Inizi con " + CREDITI_INIZIALI + " crediti.");
        System.out.println();

        // Ciclo principale del gioco: continua finche' il giocatore
        // vuole giocare e ha crediti disponibili
        boolean vuoleContinuare = true;

        while (vuoleContinuare && !giocatore.haFinitoCrediti()) {

            // Mostriamo il disclaimer prima di ogni mano
            RegoleGioco.stampaDisclaimer();

            // Giochiamo una mano
            giocaUnaMano();

            // Mostriamo le statistiche dopo ogni mano
            giocatore.stampaStatistiche();

            // Controlliamo se il giocatore ha ancora crediti
            if (giocatore.haFinitoCrediti()) {
                System.out.println();
                System.out.println("Hai esaurito tutti i tuoi crediti!");
                System.out.println("La partita e' terminata.");
                vuoleContinuare = false;
            } else {
                // Chiediamo se vuole continuare a giocare
                vuoleContinuare = chiediSeVuoleContinuare();
            }
        }

        // Fine del gioco: mostriamo statistiche finali e messaggio educativo
        System.out.println();
        System.out.println("=== STATISTICHE FINALI ===");
        giocatore.stampaStatistiche();
        RegoleGioco.stampaMessaggioFinale();

        // Chiudiamo lo Scanner
        tastiera.close();
    }

    /**
     * Gestisce una singola mano di Blackjack.
     */
    private void giocaUnaMano() {

        // Controlliamo se il mazzo ha abbastanza carte
        if (mazzo.carteRimaste() < SOGLIA_CARTE_MAZZO) {
            System.out.println("Il mazzo sta per finire. Creo un nuovo mazzo...");
            mazzo.ricreaMazzo();
        }

        // Svuotiamo le mani di giocatore e banco
        giocatore.svuotaMano();
        banco.svuotaMano();

        // --- Fase 1: Chiediamo la puntata ---
        int puntata = chiediPuntata();

        System.out.println();
        System.out.println("----------------------------------------------");
        System.out.println("  NUOVA MANO - Puntata: " + puntata + " crediti");
        System.out.println("----------------------------------------------");
        System.out.println();
        aspetta(2000);

        // --- Fase 2: Distribuzione iniziale (2 carte ciascuno) ---
        System.out.println("Distribuzione delle carte...");
        System.out.println();

        // Prima carta al giocatore
        Carta carta1Giocatore = mazzo.pescaCarta();
        giocatore.aggiungiCarta(carta1Giocatore);
        System.out.println("Prima carta al giocatore: " + carta1Giocatore);
        aspetta(2000);

        // Prima carta al banco
        Carta carta1Banco = mazzo.pescaCarta();
        banco.aggiungiCarta(carta1Banco);
        System.out.println("Prima carta al banco: " + carta1Banco);
        aspetta(2000);

        // Seconda carta al giocatore
        Carta carta2Giocatore = mazzo.pescaCarta();
        giocatore.aggiungiCarta(carta2Giocatore);
        System.out.println("Seconda carta al giocatore: " + carta2Giocatore);
        aspetta(2000);

        // Seconda carta al banco
        Carta carta2Banco = mazzo.pescaCarta();
        banco.aggiungiCarta(carta2Banco);
        System.out.println("Seconda carta al banco (coperta al giocatore)");
        aspetta(2000);

        // Mostriamo le carte: quelle del giocatore tutte scoperte,
        // quelle del banco con una carta coperta
        giocatore.mostraMano();
        banco.mostraManoConCartaCoperta();
        aspetta(2000);

        // --- Fase 3: Controlliamo Blackjack naturale ---
        boolean giocatoreHaBlackjack = giocatore.haBlackjack();
        boolean bancoHaBlackjack = banco.haBlackjack();

        if (giocatoreHaBlackjack && bancoHaBlackjack) {
            // Entrambi hanno Blackjack: pareggio
            System.out.println("*** Entrambi hanno BLACKJACK! Pareggio! ***");
            banco.mostraMano();
            giocatore.registraPareggio();
            return;
        }

        if (giocatoreHaBlackjack) {
            // Solo il giocatore ha Blackjack: vince con bonus (paga 3:2)
            System.out.println("*** BLACKJACK! Hai vinto! ***");
            banco.mostraMano();
            int vincitaBlackjack = puntata + (puntata / 2); // Pagamento 3:2
            giocatore.aggiungiCrediti(vincitaBlackjack);
            giocatore.registraVittoria();
            System.out.println("Hai vinto " + vincitaBlackjack + " crediti!");
            return;
        }

        if (bancoHaBlackjack) {
            // Solo il banco ha Blackjack: il giocatore perde
            System.out.println("*** Il Banco ha BLACKJACK! Hai perso! ***");
            banco.mostraMano();
            giocatore.rimuoviCrediti(puntata);
            giocatore.registraSconfitta();
            System.out.println("Hai perso " + puntata + " crediti.");
            return;
        }

        // --- Fase 4: Turno del giocatore ---
        boolean turnoGiocatoreFinito = false;

        while (!turnoGiocatoreFinito) {
            System.out.println("Cosa vuoi fare?");
            System.out.println("  1 - Pescare (Hit)");
            System.out.println("  2 - Stare (Stand)");
            System.out.println("  3 - Raddoppiare (Double)");
            System.out.print("Scelta: ");

            String scelta = tastiera.nextLine();

            if (scelta.equals("1")) {
                // Il giocatore pesca una carta
                Carta nuovaCarta = mazzo.pescaCarta();
                giocatore.aggiungiCarta(nuovaCarta);
                System.out.println();
                System.out.println("Hai pescato: " + nuovaCarta.toString());
                System.out.println();
                giocatore.mostraMano();
                aspetta(2000);

                // Controlliamo se ha sballato
                if (giocatore.haSballato()) {
                    System.out.println("*** HAI SBALLATO! Hai superato 21! ***");
                    turnoGiocatoreFinito = true;
                }

                // Controlliamo se ha raggiunto esattamente 21
                if (giocatore.valoreMano() == 21) {
                    System.out.println("Hai raggiunto 21! Ti fermi automaticamente.");
                    turnoGiocatoreFinito = true;
                }

            } else if (scelta.equals("2")) {
                // Il giocatore si ferma
                System.out.println();
                System.out.println("Ti sei fermato con " + giocatore.valoreMano() + " punti.");
                aspetta(2000);
                turnoGiocatoreFinito = true;

            } else if (scelta.equals("3")) {
                // Double: il giocatore raddoppia la puntata, pesca una sola carta e poi sta
                if (giocatore.numeroCarte() != 2) {
                    System.out.println("Puoi raddoppiare solo con le prime due carte.");
                    System.out.println();
                } else if (!giocatore.puoPuntare(puntata * 2)) {
                    System.out.println("Non hai abbastanza crediti per raddoppiare la puntata.");
                    System.out.println();
                } else {
                    puntata = puntata * 2;
                    Carta nuovaCarta = mazzo.pescaCarta();
                    giocatore.aggiungiCarta(nuovaCarta);
                    System.out.println();
                    System.out.println("Hai scelto DOUBLE. Nuova puntata: " + puntata + " crediti.");
                    System.out.println("Hai pescato: " + nuovaCarta.toString());
                    System.out.println();
                    giocatore.mostraMano();
                    aspetta(2000);
                    turnoGiocatoreFinito = true;
                }

            } else {
                System.out.println("Scelta non valida! Inserisci 1, 2 o 3.");
            }
        }

        // --- Fase 5: Se il giocatore ha sballato, perde subito ---
        if (giocatore.haSballato()) {
            banco.mostraMano();
            giocatore.rimuoviCrediti(puntata);
            giocatore.registraSconfitta();
            System.out.println("Hai perso " + puntata + " crediti.");
            return;
        }

        // --- Fase 6: Turno del banco ---
        System.out.println();
        System.out.println("--- Turno del Banco ---");
        System.out.println();
        banco.mostraMano();
        aspetta(2000);

        while (banco.devePescare()) {
            Carta cartaBanco = mazzo.pescaCarta();
            banco.aggiungiCarta(cartaBanco);
            System.out.println("Il Banco pesca: " + cartaBanco.toString());
            System.out.println();
            banco.mostraMano();

            // Piccola pausa per rendere il gioco piu' leggibile
            aspetta(1000);
        }

        // --- Fase 7: Determiniamo il vincitore ---
        System.out.println("----------------------------------------------");
        System.out.println("          RISULTATO DELLA MANO");
        System.out.println("----------------------------------------------");
        System.out.println();
        giocatore.mostraMano();
        banco.mostraMano();
        aspetta(2000);

        int punteggioGiocatore = giocatore.valoreMano();
        int punteggioBanco = banco.valoreMano();

        if (banco.haSballato()) {
            // Il banco ha sballato: vince il giocatore
            System.out.println("*** Il Banco ha sballato! HAI VINTO! ***");
            giocatore.aggiungiCrediti(puntata);
            giocatore.registraVittoria();
            System.out.println("Hai vinto " + puntata + " crediti!");

        } else if (punteggioGiocatore > punteggioBanco) {
            // Il giocatore ha un punteggio piu' alto
            System.out.println("*** HAI VINTO! " + punteggioGiocatore
                    + " contro " + punteggioBanco + " ***");
            giocatore.aggiungiCrediti(puntata);
            giocatore.registraVittoria();
            System.out.println("Hai vinto " + puntata + " crediti!");

        } else if (punteggioGiocatore < punteggioBanco) {
            // Il banco ha un punteggio piu' alto
            System.out.println("*** HAI PERSO! " + punteggioGiocatore
                    + " contro " + punteggioBanco + " ***");
            giocatore.rimuoviCrediti(puntata);
            giocatore.registraSconfitta();
            System.out.println("Hai perso " + puntata + " crediti.");

        } else {
            // Pareggio (push)
            System.out.println("*** PAREGGIO! Entrambi con " + punteggioGiocatore
                    + " punti ***");
            System.out.println("La puntata ti viene restituita.");
            giocatore.registraPareggio();
        }
    }

    /**
     * Chiede al giocatore quanto vuole puntare.
     * Controlla che la puntata sia valida.
     *
     * @return la puntata scelta dal giocatore
     */
    private int chiediPuntata() {
        int puntata = 0;
        boolean puntataValida = false;

        while (!puntataValida) {
            System.out.println("Crediti disponibili: " + giocatore.getCreditiAttuali());
            System.out.print("Quanto vuoi puntare? ");

            String input = tastiera.nextLine();

            // Proviamo a convertire l'input in un numero
            boolean inputValido = true;
            int numero = 0;

            // Controlliamo che l'input contenga solo cifre
            if (input.length() == 0) {
                inputValido = false;
            } else {
                for (int i = 0; i < input.length(); i++) {
                    char carattere = input.charAt(i);
                    if (carattere < '0' || carattere > '9') {
                        inputValido = false;
                    }
                }
            }

            if (inputValido) {
                // Convertiamo la stringa in numero con Integer.parseInt
                // Usiamo un try-catch semplice nel caso di numeri troppo grandi
                try {
                    numero = Integer.parseInt(input);
                } catch (NumberFormatException errore) {
                    inputValido = false;
                }
            }

            if (!inputValido) {
                System.out.println("Inserisci un numero valido!");
                System.out.println();
            } else if (numero <= 0) {
                System.out.println("La puntata deve essere maggiore di zero!");
                System.out.println();
            } else if (!giocatore.puoPuntare(numero)) {
                System.out.println("Non hai abbastanza crediti per questa puntata!");
                System.out.println("Crediti disponibili: " + giocatore.getCreditiAttuali());
                System.out.println();
            } else {
                puntata = numero;
                puntataValida = true;
            }
        }

        return puntata;
    }

    /**
     * Chiede al giocatore se vuole giocare un'altra mano.
     *
     * @return true se il giocatore vuole continuare, false se vuole smettere
     */
    private boolean chiediSeVuoleContinuare() {
        while (true) {
            System.out.println();
            System.out.println("Vuoi giocare un'altra mano?");
            System.out.println("  1 - Si, continua");
            System.out.println("  2 - No, esci");
            System.out.print("Scelta: ");

            String scelta = tastiera.nextLine();

            if (scelta.equals("1")) {
                return true;
            } else if (scelta.equals("2")) {
                return false;
            } else {
                System.out.println("Scelta non valida! Inserisci 1 o 2.");
            }
        }
    }

    /**
     * Stampa il messaggio di benvenuto.
     */
    private void stampaBenvenuto() {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("     ____  _            _    _            _   ");
        System.out.println("    | __ )| | __ _  ___| | _(_) __ _  ___| | __");
        System.out.println("    |  _ \\| |/ _` |/ __| |/ / |/ _` |/ __| |/ /");
        System.out.println("    | |_) | | (_| | (__|   <| | (_| | (__|   < ");
        System.out.println("    |____/|_|\\__,_|\\___|_|\\_\\ |\\__,_|\\___|_|\\_\\");
        System.out.println("                            _/ |               ");
        System.out.println("                           |__/                ");
        System.out.println("         GIOCO DIDATTICO DI BLACKJACK");
        System.out.println("==============================================");
        System.out.println();
    }

    /**
     * Fa una piccola pausa nel programma (in millisecondi).
     * Serve per rendere il gioco piu' leggibile quando il banco pesca.
     *
     * @param millisecondi durata della pausa
     */
    private void aspetta(int millisecondi) {
        try {
            Thread.sleep(millisecondi);
        } catch (InterruptedException errore) {
            // Se la pausa viene interrotta, non facciamo nulla
        }
    }
}