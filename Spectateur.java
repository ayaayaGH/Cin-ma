public class Spectateur {

    private static int nbSpectateurs = 0;

    private final int id;
    private String nom;
    private String prenom;

    public Spectateur() {
        this("Inconnu", "Inconnu");
    }

    public Spectateur(String nom, String prenom) {
        nbSpectateurs++;
        id = nbSpectateurs;

        setNom(nom);
        setPrenom(prenom);
    }

    public Spectateur(Spectateur autre) {
        this(autre.nom, autre.prenom);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (Personne.texteValide(nom)) {
            this.nom = nom;
        } else {
            System.out.println("Nom invalide.");
        }
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        if (Personne.texteValide(prenom)) {
            this.prenom = prenom;
        } else {
            System.out.println("Prenom invalide.");
        }
    }

    public static int getNombreSpectateurs() {
        return nbSpectateurs;
    }

    @Override
    public String toString() {
        return "Spectateur #" + id
                + " : " + prenom + " " + nom;
    }
}