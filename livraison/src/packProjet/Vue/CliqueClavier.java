package packProjet;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CliqueClavier implements KeyListener {

    private ModeleTaquin modele;
    private FenetreJeu fenetre;

    public CliqueClavier(ModeleTaquin modele, FenetreJeu fenetre) {
        this.modele = modele;
        this.fenetre = fenetre;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        
        int valeur = e.getKeyCode();

        switch (valeur) {
            case KeyEvent.VK_UP:
                modele.moveVoid(2);
                break;
            case KeyEvent.VK_RIGHT:
                modele.moveVoid(1);
                break;
            case KeyEvent.VK_LEFT:
                modele.moveVoid(3);
                break;
            case KeyEvent.VK_DOWN:
                modele.moveVoid(0);
                break;
        }
        fenetre.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {} 
    

    @Override
    public void keyTyped(KeyEvent e) {}
        
    
}
