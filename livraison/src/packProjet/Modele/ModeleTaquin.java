package packProjet;

import java.util.ArrayList;
import java.util.Random;

/*
 * Modèle globale du projet, contient la structure de matrice du jeu reposant sur des cases
 */
public class ModeleTaquin extends ControleurTaquin{
    private ArrayList<ArrayList<Case>> matrice; // Matrice carrée 3x3
    public ModeleTaquin(){
        Random rand = new Random();
        int maxShuffle = rand.nextInt(9); // Nombre d'échange de cases avec le vide
        int x = 1;
        this.matrice = new ArrayList<ArrayList<Case>>();
        for (int i = 0; i < 3; i++) {
            this.matrice.add(new ArrayList<Case>());
            for (int y = 0; y < 3; y++) {
                this.matrice.get(i).add(new Case(x)); 
                x++;
            }
        }
        this.matrice.get(2).set(2, new Case(-1));
        for (int i = 0; i < maxShuffle; i++) {
            this.moveVoid(rand.nextInt(4)); // direction de 0 à 3 (bas droite haut gauche) et skip l'appel si pas de possibilité
        }
    }
    public ArrayList<ArrayList<Case>> getCases(){return this.matrice;}
    public Case getCase(int x , int y) {return this.matrice.get(y).get(x);}

    public int getVideX() {
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                if (this.matrice.get(y).get(x).getValeur() == -1) {
                    return x;
                }
            }
        }
        // Si aucune case vide n'est trouvée, retourne -1 (ou une autre valeur par défaut)
        return -1;
    }
    
    public int getVideY() {
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                if (this.matrice.get(y).get(x).getValeur() == -1) {
                    return y;
                }
            }
        }
        // Si aucune case vide n'est trouvée, retourne -1 (ou une autre valeur par défaut)
        return -1;
    }
    

    // Les deux valeurs à changer
    public void suivant(Case case1, Case case2, Boolean flag){
        int x1 = 0; int x2 = 0; int y1 = 0; int y2 = 0;
        for (int x = 0; x < this.matrice.size(); x++) {
            for (int y = 0; y < this.matrice.get(x).size(); y++) {
                if (this.matrice.get(x).get(y) == case1){
                    x1 = x; y1 = y;
                } else if (this.matrice.get(x).get(y) == case2){
                    x2 = x; y2 = y;
                }
            }
        }
        if (x1 == 0 || x2 == 0 || y1 == 0 || y2 == 0) {System.err.println("la mort");}
        else {if (flag == true) {this.changementMatrice();}}
    }
    public void affichageTerminal(){
        int longueur = this.matrice.get(0).size();
        for (int i = 0; i < longueur; i++) {
            System.out.print("--");
        }
        System.out.println("\n");
        for (ArrayList<Case> list : this.matrice) {
            for (Case cell : list) {
                if (cell.getValeur() == -1){
                    System.out.print("€ ");
                } else {
                    System.out.print(cell.getValeur());
                }
            }
            System.out.println();
        }
    }
    public void moveVoid(int direction){
        Boolean flag = false;
        for (ArrayList<Case> arrayList : matrice) {
            for (Case case1 : arrayList) {
                int indexLigne = this.matrice.indexOf(arrayList);
                int indexColonne = arrayList.indexOf(case1);
                if (case1.getValeur() == -1){
                    switch (direction) {
                        case 0: // bas
                            if(indexLigne < 2 && indexLigne >= 0) {
                                Case temp = case1;
                                Case case2 = this.matrice.get(indexLigne+1).get(indexColonne);
                                this.matrice.get(indexLigne).set(indexColonne, case2);
                                this.matrice.get(indexLigne+1).set(indexColonne, temp);
                            }
                            break;
                        case 1: // droite
                        if(indexColonne < 2 && indexColonne >= 0) {
                            Case temp = case1;
                            Case case2 =  this.matrice.get(indexLigne).get(indexColonne+1);
                            this.matrice.get(indexLigne).set(indexColonne, case2);
                            this.matrice.get(indexLigne).set(indexColonne+1, temp);
                        }
                            break;

                        case 2: // haut
                            if(indexLigne > 0 && indexLigne <= 2) {
                                Case temp = case1;
                                Case case2 = this.matrice.get(indexLigne-1).get(indexColonne);
                                this.matrice.get(indexLigne).set(indexColonne, case2);
                                this.matrice.get(indexLigne-1).set(indexColonne, temp);
                            }
                            break;

                        case 3: // gauche
                            if(indexColonne > 0 && indexColonne <= 2) {
                                Case temp = case1;
                                Case case2 =  this.matrice.get(indexLigne).get(indexColonne-1);
                                this.matrice.get(indexLigne).set(indexColonne, case2);
                                this.matrice.get(indexLigne).set(indexColonne-1, temp);
                            }
                            break;
                        default:
                            break;
                    }
                    flag = true;
                    break;
                }

            }
        if (flag){break;}
        }
    }
}
