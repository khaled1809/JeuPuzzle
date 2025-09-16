package packProjet;

import java.util.ArrayList;

/*
 * Résume flux de contrôle(wikipedia)
    * (1) la requête envoyée depuis la vue est analysée par le contrôleur (via par exemple un handler ou callback)
    * (2) le contrôleur demande au modèle approprié d'effectuer les traitements et notifie à la vue que la requête est traitée
    * (3) la vue notifiée fait une requête au modèle pour se mettre à jour 
    * (par exemple affiche le résultat du traitement via le modèle).
 */
public class ControleurTaquin {
   private ArrayList<Ecouteur> ecouteurs ;
   public ControleurTaquin() {
       this.ecouteurs = new ArrayList<Ecouteur>();
   }
   public void ajoutEcouteur(Ecouteur e){
           ecouteurs.add(e);
   }
   public void retraitEcouteur(Ecouteur e){
      ecouteurs.remove(e);
   }
   protected void changementMatrice(){
       for (Ecouteur ecouteur : ecouteurs) {
          ecouteur.ModeleMisAJour(this); 
       }
   }
}
