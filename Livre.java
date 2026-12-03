public class Livre {

    private Long id;
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible = true;

    public Livre(Long id, String titre, String auteur, int annee) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public int getAnnee() {
        return annee;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void emprunter() {
        if (!disponible) {
            throw new IllegalStateException("Le livre \"" + titre + "\" est déjà emprunté.");
        }
        disponible = false;
    }
}