package modello;


public class Carta {

    // Attributi privati della carta
    private String seme;
    private String nome;
    private int valore;

    public Carta(String seme, String nome, int valore) {
        this.seme = seme;
        this.nome = nome;
        this.valore = valore;
    }

    // --- Metodi getter ---

    public String getSeme() {
        return seme;
    }

    public String getNome() {
        return nome;
    }


    public int getValore() {
        return valore;
    }

    public boolean isAsso() {
        return nome.equals("Asso");
    }

    public String toString() {
        String simboloSeme = switch (seme) {
            case "Cuori" -> "♥";
            case "Quadri" -> "♦";
            case "Fiori" -> "♣";
            case "Picche" -> "♠";
            default -> "?";
        };

        return nome + simboloSeme;
    }
}