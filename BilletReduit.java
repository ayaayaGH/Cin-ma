public class BilletReduit {

    private static int nbBilletsReduits = 0;

    private final int id;
    private String siege;
    private double prix;

    public BilletReduit() {
        this("Non attribue", 0);
    }

    public BilletReduit(String siege, double prix) {
        nbBilletsReduits++;
        id = nbBilletsReduits;

        setSiege(siege);
        setPrix(prix);
    }

    public BilletReduit(BilletReduit autre) {
        this(autre.siege, autre.prix);
    }

    public int getId() {
        return id;
    }

    public String getSiege() {
        return siege;
    }

    public void setSiege(String siege) {
        if (Personne.texteValide(siege)) {
            this.siege = siege;
        } else {
            System.out.println("Siege invalide.");
        }
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (Billet.prixValide(prix)) {
            this.prix = prix;
        } else {
            System.out.println("Prix invalide.");
        }
    }

    @Override
    public String toString() {
        return "Billet reduit #" + id
                + " siege : " + siege
                + " prix : " + prix;
    }
}