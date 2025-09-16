package packProjet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

class FenetreJeu extends JPanel {
    private ModeleTaquin modele;
    public final int tailleMatrice;

    public int getTailleMatrice() {
        return tailleMatrice / 3;
    }

    public FenetreJeu(ModeleTaquin modele, int size) {
        this.modele = modele;
        this.tailleMatrice = size;
        setPreferredSize(new Dimension(tailleMatrice, tailleMatrice));
        CliqueClavier clique = new CliqueClavier(modele,this) ;
        addKeyListener(clique);
        setFocusable(true); //Permet de recevoir le focus pour détecter les événements de clavier
    }


    
    public String IntoString(int nombre) {
        return Integer.toString(nombre);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int cellSize = tailleMatrice / 3;

        for (int i = 0; i <= 3; i++) {
            int linePosition = i * cellSize;
            g.setColor(Color.GRAY);
            g.drawLine(0, linePosition, tailleMatrice, linePosition);
            g.drawLine(linePosition, 0, linePosition, tailleMatrice);
        }

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
            
                int valeur = this.modele.getCase(x, y).getValeur() ;
                if(valeur == -1) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(Color.BLACK);
                }
                g.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);
                g.setColor(Color.RED);
                g.drawRect(x * cellSize, y * cellSize, cellSize, cellSize);
                
                g.setColor(Color.WHITE);
                g.setFont(g.getFont().deriveFont(80f)); 

                String text = IntoString(valeur) ;
                FontMetrics metrics = g.getFontMetrics();
                int Positionx = x * cellSize + 150 ;
                int PositionY = y * cellSize + 175 ;
                if(valeur != -1) {
                g.drawString(text, Positionx , PositionY );
                }
            }
        }
    }

}
