
package app;
import model.Commande;
import model.Produit;
import service.GestionCommande;

import java.util.Scanner;




public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        Produit[] produits=new Produit[10];
        int nbProduits=0;

        GestionCommande gc=new GestionCommande();
        int choix;
        do {
            System.out.println("****** AFFICHER LE MENU ******");
            System.out.println("1. Ajouter produits");
            System.out.println("2. Afficher le produit");
            System.out.println("3. Creer une commande");
            System.out.println("4. Ajouter produit a une commande");
            System.out.println("5. Afficher les commandes");
            System.out.println("6. Afficher chiffre d'affaire");
            System.out.println("7. Quitter");
            System.out.println("Votre choix");

            choix=sc.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("nom: ");
                    String nom = sc.nextLine();
                    System.out.println("prix: ");
                    double prix = sc.nextDouble();
                    System.out.println("stock: ");
                    int stock = sc.nextInt();

                    produits[nbProduits++]=new Produit(id, nom, prix, stock);

                    break;
                case 2:
                    for (int i=0;i<nbProduits;i++){
                        produits[i].afficherProduit();

                    }
                    break;
                case 3:
                    System.out.println("id commande:");
                    int idCommande=sc.nextInt();
                    gc.ajouterCommande();
                    break;
                case 4:
                    System.out.println("Index commande : ");
                    int indexCommande = sc.nextInt();

                    System.out.println("Index produit : ");
                    int indexProd = sc.nextInt();

                    System.out.println("Quantité : ");
                    int qte = sc.nextInt();


                    if (indexCommande >= 0 && indexCommande < gc.getNbCommandes()) {

                        Commande commande = gc.getCommande(indexCommande);

                        if (commande == null) {
                            System.out.println("Commande inexistante !");
                            break;
                        }


                        if (indexProd >= 0 && indexProd < nbProduits) {

                            Produit p = produits[indexProd];

                            if (p == null) {
                                System.out.println("Produit introuvable !");
                                break;
                            }

                            if (qte <= 0) {
                                System.out.println("Quantité invalide !");
                                break;
                            }

                            commande.ajouterProduit(p, qte);
                            System.out.println("Produit ajouté avec succès ");

                        } else {
                            System.out.println("Produit invalide ");
                        }

                    } else {
                        System.out.println("Commande invalide ");
                    }
                    break;
                case 5:
                    gc.afficherCommande();
                    break;
                case 6:
                    System.out.println(" chiffre d'affaire:" +gc.calculerChiffreAffaire());
                    break;
                case 7:
                    System.out.println("Quitter");


                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + choix);
            }

        }
        while (choix !=0);
        sc.close();
    }

}
