package packProjet;

// Ecouteur relie la vue et le controleur
public class VueTerminal implements Ecouteur{
    private ModeleTaquin matrice;
    public VueTerminal(ModeleTaquin matrice){
        this.matrice = matrice;
        this.matrice.ajoutEcouteur(this);
    }
    public void ModeleMisAJour(Object source){
        this.matrice.affichageTerminal();
    }
}
