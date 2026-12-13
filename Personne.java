public class Personne {

    private static int nbPersonnes = 0;

    private final int id;
    private String nom;
    private String prenom;

    public Personne() {
        this("Inconnu", "Inconnu");
    }

    public Personne(String nom, String prenom) {
        nbPersonnes++;
        id = nbPersonnes;

        setNom(nom);
        setPrenom(prenom);
    }

    public Personne(Personne autre) {
        this(autre.nom, autre.prenom);
    }

    public static boolean texteValide(String texte) {
        return texte != null && !texte.isEmpty();
    }

    public static int getNombrePersonnes() {
        return nbPersonnes;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (texteValide(nom)) {
            this.nom = nom;
        } else {
            System.out.println("Nom invalide.");
        }
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        if (texteValide(prenom)) {
            this.prenom = prenom;
        } else {
            System.out.println("Prenom invalide.");
        }
    }

    @Override
    public String toString() {
        return "Personne #" + id
                + " : " + prenom + " " + nom;
    }
}