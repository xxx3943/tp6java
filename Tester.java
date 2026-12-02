package techStoree;
import java.util.ArrayList;
import java.util.Scanner;
public class Tester {
    static Scanner sc = new Scanner(System.in);
    static int lireInt(String m) {
    	System.out.print(m);
    	while (!sc.hasNextInt()) { 
    		sc.next();
    		System.out.print(m);
    		} 
    	int v = sc.nextInt();
    	sc.nextLine();
    	return v; 
    	}
    static double lireDouble(String m) {
    	System.out.print(m);
    	while (!sc.hasNextDouble()) {
    		sc.next(); 
    		System.out.print(m); 
    		} 
    	double v = sc.nextDouble();
    	sc.nextLine();
    	return v; 
    	}
    static String lire(String m) {
    	System.out.print(m);
    	return sc.nextLine().trim(); }
    public static void main(String[] args) {
        Stock stock = new Stock();
        Element panierlist=new Element();
        Administrateur gerant = new Administrateur("11111111", "Ben Ali", "Salah","Jendouba",8160, stock);
        Client client = new Client("22222222", "Trabelsi", "Amel","Jendouba",8160,panierlist);
        Element e1=new Element(1000, "Souris",genererreference("Souris",1000), 25.5, 10);
        Element e2=new Element(2000, "Clavier",genererreference("Clavier",2000), 60, 5);
        Element e3=new Element(3000, "Ecran",genererreference("Ecran",3000), 450, 3);
        gerant.ajouterArt(e1);
        gerant.ajouterArt(e2);
        gerant.ajouterArt(e3);
        int c;
        do {
            c = lireInt("\n0 : Gérant, 1 : Client, 2 : Quitter\n> ");
            if (c == 0) menuGerant(gerant); else if (c == 1) menuClient(client, stock);
        } while (c != 2);
    }
    static void menuGerant(Administrateur g) {
        int c;
        do {
            c = lireInt("\n0 Ajouter | 1 Modifier | 2 Supprimer | 3 Afficher stock | 4 Afficher gérant | 5 Quitter\n> ");
            switch (c) {
                case 0: g.ajouterArt(lire("id :"),lire("Nom: "), lire("ref: "), lireDouble("Prix: "), lireInt("Quantité: "), lire("Catégorie: "));
                break;
                case 1: if (!g.modifierArticle(lire("Réf: "), lire("Nouveau nom: "), lireDouble("Nouveau prix: "), lireInt("Nouvelle quantité: "))) System.out.println("Référence inconnue."); break;
                case 2: if (!g.supprimerArt(lire("Réf: "))) ;System.out.println("Référence inconnue."); break;
                case 3: g.afficherStock(); break;
                case 4: System.out.println(g); break;
            }
        } while (c != 5);
    }
    static void menuClient(Client cl, Stock stock) {
        System.out.println("Bonjour cher/chère client(e)");
        int c;
        do {
            c = lireInt("\n0 Ajouter au panier | 1 Consulter panier | 2 Consulter stock | 3 Modifier quantité\n4 Supprimer du panier | 5 Finaliser | 6 Annuler | 7 Quitter\n> ");
            switch (c) {
                case 0: cl.ajouterAuPanier(stock, lire("Réf: "), lireInt("Quantité: ")); break;
                case 1: cl.afficherMonpanier(); break;
                case 2: if (lireInt("0 Croissant, 1 Décroissant: ") == 0) cl.afficherStockCroissant(stock); else cl.afficherStockDecroissant(stock); break;
                case 3: cl.mettreAjourQuantite(lire("Réf: "), lireInt("Nouvelle quantité: ")); break;
                case 4: cl.supprimerArticle(lire("Réf: ")); break;
                case 5: cl.finaliserCommande(stock); break;
                case 6: cl.annulerCommande(); break;
            }
        } while (c != 7);
    }
    public static String genererreference(String nom,int id) {
		String ref="";
		for (int i=0;i<nom.length();i++) {
			if(i%5==0) {
				char x=nom.charAt(i);
				if(x!=' ') {
					ref =ref + x;
				}
			}
		}
		return ref+ id;
	}
}
