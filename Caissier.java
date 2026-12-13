public class Caissier {

    private static int nbCaissiers = 0;

    private final int id;
    private String nom;
    private String prenom;
    private double salaireMensuel;

    public Caissier() {
        this("Inconnu", "Inconnu", 0);
    }

    public Caissier(String nom, String prenom) {
        this(nom, prenom, 0);
    }

    public Caissier(String nom, String prenom,
                    double salaireMensuel) {

        nbCaissiers++;
        id = nbCaissiers;

        setNom(nom);
        setPrenom(prenom);
        setSalaireMensuel(salaireMensuel);
    }

    public Caissier(Caissier autre) {
        this(autre.nom, autre.prenom, autre.salaireMensuel);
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

    public double getSalaireMensuel() {
        return salaireMensuel;
    }

    public void setSalaireMensuel(double salaireMensuel) {
        if (salaireMensuel >= 0) {
            this.salaireMensuel = salaireMensuel;
        } else {
            System.out.println("Salaire invalide.");
        }
    }

    public static int getNombreCaissiers() {
        return nbCaissiers;
    }

    @Override
    public String toString() {
        return "Caissier #" + id
                + " : " + prenom + " " + nom
                + ", salaire mensuel : " + salaireMensuel;
    }
}