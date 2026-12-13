public class BilletEnfant {

    private static int nbBilletsEnfants = 0;

    private final int id;
    private String siege;
    private double prix;

    public BilletEnfant() {
        this("Non attribue", 0);
    }

    public BilletEnfant(String siege, double prix) {
        nbBilletsEnfants++;
        id = nbBilletsEnfants;

        setSiege(siege);
        setPrix(prix);
    }

    public BilletEnfant(BilletEnfant autre) {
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
        return "Billet enfant #" + id
                + " : siege " + siege
                + ", prix : " + prix;
    }
}