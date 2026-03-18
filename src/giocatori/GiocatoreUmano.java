package giocatori;
public class GiocatoreUmano extends Giocatore {

    private int creditiAttuali;
    private int maniVinte;
    private int maniPerse;
    private int maniPareggiate;
    private int totaleCreditiVinti;
    private int totaleCreditiPersi;

    public GiocatoreUmano(String nome, int creditiIniziali) {
        super(nome);
        this.creditiAttuali = creditiIniziali;
        this.maniVinte = 0;
        this.maniPerse = 0;
        this.maniPareggiate = 0;
        this.totaleCreditiVinti = 0;
        this.totaleCreditiPersi = 0;
    }
    public int getCreditiAttuali() {
        return creditiAttuali;
    }
    public void aggiungiCrediti(int quantita) {
        creditiAttuali = creditiAttuali + quantita;
        totaleCreditiVinti = totaleCreditiVinti + quantita;
    }
    public void rimuoviCrediti(int quantita) {
        creditiAttuali = creditiAttuali - quantita;
        totaleCreditiPersi = totaleCreditiPersi + quantita;
    }
    public boolean puoPuntare(int puntata) {
        return puntata > 0 && puntata <= creditiAttuali;
    }
    public boolean haFinitoCrediti() {
        return creditiAttuali <= 0;
    }
    public void registraVittoria() {
        maniVinte = maniVinte + 1;
    }

    public void registraSconfitta() {
        maniPerse = maniPerse + 1;
    }

    public void registraPareggio() {
        maniPareggiate = maniPareggiate + 1;
    }

    public int maniGiocate() {
        return maniVinte + maniPerse + maniPareggiate;
    }

    public void stampaStatistiche() {
        int totaliGiocate = maniGiocate();
        double percentualeVittoria = 0;
        double percentualeSconfitta = 0;

        if (totaliGiocate > 0) {
            percentualeVittoria = Math.round(((double) (maniVinte * 100) / totaliGiocate)*10.0)/ 10.0;
            percentualeSconfitta = Math.round(((double) (maniPerse * 100) / totaliGiocate)*10.0)/ 10.0;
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