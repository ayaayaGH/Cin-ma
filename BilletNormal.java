public class BilletNormal {

    private static int nbBilletsNormaux = 0;

    private final int id;
    private String siege;
    private double prix;

    public BilletNormal() {
        this("Non attribue", 0);
    }

    public BilletNormal(String siege, double prix) {
        nbBilletsNormaux++;
        id = nbBilletsNormaux;

        setSiege(siege);
        setPrix(prix);
    }

    public BilletNormal(BilletNormal autre) {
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
        return "Billet normal #" + id
                + " : siege " + siege
                + ", prix : " + prix;
    }
}