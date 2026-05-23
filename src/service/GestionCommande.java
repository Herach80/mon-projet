package service;
import model.Commande;

public class GestionCommande {
    private Commande[] commandes;
    private int nbCommandes;
    private Commande Commande;

    public GestionCommande(){
        commandes=new Commande[10];
        nbCommandes=0;
    }

    public void ajouterCommande(){

        commandes[nbCommandes]=Commande;
        nbCommandes++;
    }
    public void  afficherCommande(){
        for (int i=0;i<nbCommandes;i++){
            commandes[i].afficherCommande();
            System.out.println("**********");
        }
    }
    public int calculerChiffreAffaire(){
        int total=0;
        for (int i=0;i<nbCommandes;i++){
            total+=commandes[i].calculerTotal();
        }
        return  total;
    }

    public Commande getCommande(int index) {
        if (index < 0 || index >= nbCommandes) {
            throw new IllegalArgumentException("Index commande invalide : " + index);
        }

        return commandes[index];
    }
    public int getNbCommandes(){
        return nbCommandes;
    }




}
