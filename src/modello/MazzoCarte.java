// File: modello/MazzoCarte.java
package modello;

import java.util.ArrayList;
import java.util.Random;

/**
 * Classe che rappresenta un mazzo di 52 carte da gioco.
 * Permette di creare il mazzo, mescolarlo e pescare carte.
 */
public class MazzoCarte {

    // Lista che contiene tutte le carte del mazzo
    private ArrayList<Carta> carte;

    // Generatore di numeri casuali per mescolare
    private Random generatoreCasuale;

    /**
     * Costruttore: crea un mazzo completo di 52 carte e lo mescola.
     */
    public MazzoCarte() {
        carte = new ArrayList<Carta>();
        generatoreCasuale = new Random();
        creaMazzo();
        mescola();
    }

    /**
     * Crea tutte le 52 carte del mazzo.
     * 4 semi x 13 valori = 52 carte.
     */
    private void creaMazzo() {
        // Array con i 4 semi
        String[] semi = {"Cuori", "Quadri", "Fiori", "Picche"};

        // Array con i 13 nomi delle carte
        String[] nomi = {
                "Asso", "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack", "Queen", "King"
        };

        // Array con i 13 valori corrispondenti
        // L'Asso vale 11 (verra' corretto a 1 se si sballa)
        int[] valori = {11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};

        // Svuotiamo il mazzo prima di riempirlo
        carte.clear();

        // Per ogni seme, creiamo tutte le 13 carte
        for (int i = 0; i < semi.length; i++) {
            for (int j = 0; j < nomi.length; j++) {
                Carta nuovaCarta = new Carta(semi[i], nomi[j], valori[j]);
                carte.add(nuovaCarta);
            }
        }
    }

    /**
     * Mescola il mazzo scambiando le carte in posizioni casuali.
     * Usa l'algoritmo di Fisher-Yates (versione semplificata).
     */
    public void mescola() {
        int dimensioneMazzo = carte.size();

        for (int i = dimensioneMazzo - 1; i > 0; i--) {
            // Scegliamo una posizione casuale tra 0 e i
            int posizioneCasuale = generatoreCasuale.nextInt(i + 1);

            // Scambiamo la carta in posizione i con quella in posizione casuale
            Carta cartaTemporanea = carte.get(i);
            carte.set(i, carte.get(posizioneCasuale));
            carte.set(posizioneCasuale, cartaTemporanea);
        }
    }

    /**
     * Pesca (rimuove e restituisce) la carta in cima al mazzo.
     *
     * @return la carta pescata, oppure null se il mazzo e' vuoto
     */
    public Carta pescaCarta() {
        if (carte.size() > 0) {
            // Rimuoviamo e restituiamo la prima carta (indice 0)
            return carte.remove(0);
        }
        // Se il mazzo e' vuoto, restituiamo null
        return null;
    }

    /**
     * Restituisce il numero di carte rimaste nel mazzo.
     *
     * @return numero di carte rimaste
     */
    public int carteRimaste() {
        return carte.size();
    }

    /**
     * Ricrea il mazzo da zero e lo mescola.
     * Utile quando le carte si esauriscono.
     */
    public void ricreaMazzo() {
        creaMazzo();
        mescola();
    }
}