package packProjet;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import packProjet.ModeleTaquin;

public class CliqueSouris extends MouseAdapter {

    private ModeleTaquin modele;
    private FenetreJeu fenetre;

    public CliqueSouris(ModeleTaquin modele , FenetreJeu fenetre) {
        this.modele = modele;
        this.fenetre = fenetre;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        super.mouseClicked(e);

        // Obtient les coordonnées de la cellule cliquée
        int cellSize = fenetre.getTailleMatrice();
        int xs = e.getX() / cellSize;
        int ys = e.getY() / cellSize;

        // Obtient les coordonnées de la case vide (-1)
        int videX = modele.getVideX();
        int videY = modele.getVideY();

        
        //droit
        if (  (xs - videX == 1) && (ys == videY) ) {
            modele.moveVoid(1);
        }

        //gauche
        if (  (xs - videX == -1) && (ys == videY) ) {
            

        }

        //haut
        if (  (xs == videX) && (ys - videY == 1) ) {
            modele.moveVoid(2);
        }

        if (  (xs == videX) && ( ys - videY == -1) ) {
            modele.moveVoid(0);
        }

    }
}
