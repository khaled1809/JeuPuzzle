package packProjet;

public class DemoInterface {
    public static void main(String[] args) throws InterruptedException {
        ModeleTaquin modele = new ModeleTaquin();
        FrameJeu frame = new FrameJeu(1000, modele);
        System.out.println("The end");
    }
}
