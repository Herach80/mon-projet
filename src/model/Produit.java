package model;

public class Produit {
    private int id;
    private String nom;
    private double prix;
    private int stock;


    public Produit(int id, String nom, double prix, int stock){
        this.id=id;
        this.nom=nom;
        setPrix(prix);
        setStock(stock);
    }

    private void setPrix(double prix) {
        if (prix > 0){
            this.prix=prix;
        }else{
            System.out.println("le prix est invalide");
        }
    }

    void setStock(int stock) {
        if (stock >= 0){
            this.stock=stock;

        }else {
            System.out.println("le stock est invalide");
        }
    }
    public int getId(){
        return id;
    }
    public String getNom(){
        return nom;
    }
    public double getPrix(){
        return prix;
    }
    public int getStock(){
        return stock;
    }

    public void afficherProduit(){
        System.out.println("ID" +id+ "\n NOM" +nom+ "\n PRIX" +prix+ "\n STOCK" +stock);
    }


}
