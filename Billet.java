
public class Billet {

    private static int nbBillets = 0;

    public static final double PRIX_MIN = 0.0;

    private final int id;
    private String siege;
    private double prix;

    public Billet() {
        this("Non attribue", 0);
    }

    public Billet(String siege, double prix) {
        nbBillets++;
        id = nbBillets;

        setSiege(siege);
        setPrix(prix);
    }

    public Billet(Billet autre) {
        this(autre.siege, autre.prix);
    }

    public static boolean prixValide(double prix) {
        return prix >= PRIX_MIN;
    }

    public static int getNombreBillets() {
        return nbBillets;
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
        if (prixValide(prix)) {
            this.prix = prix;
        } else {
            System.out.println("Prix invalide.");
        }
    }

    @Override
    public String toString() {
        return "Billet #" + id
                + " : siege " + siege
                + ", prix : " + prix;
    }
}