package model;

public class Commande {
    private int idCommande;
    private Produit[] produits;
    private int [] quantite;
    private int nombreProduits;

    public Commande(int idCommande) {
        this.idCommande=idCommande;
        produits=new Produit[10];
        quantite=new int[10];
        nombreProduits=0;
    }

    public void ajouterProduit(Produit p , int qte){
        if(p.getStock()<qte){
            System.out.println("stock insuffisant");
            return;
        }
        produits[nombreProduits]=p;
        quantite[nombreProduits]=qte;
        nombreProduits++;

        p.setStock(p.getStock()-qte);
        System.out.println("produits ajouter");
    }
    public double calculerTotal(){
        double total=0;
        for (int  i=0;i<nombreProduits;i++){
            total=total+produits[i].getPrix()*quantite[i];
        }
        return total;

    }
    public void afficherCommande(){
        System.out.println("commande ID" +idCommande);
        for (int i=0;i<nombreProduits;i++){
            System.out.println(produits[i].getNom()+"quatite" +quantite[i]);


        }
        System.out.println("total:" +calculerTotal());
    }

}
