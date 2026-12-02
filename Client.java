package techStoree;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
public class Client extends Personne{
	private ArrayList<Element> panierlist;

	public Client(String cin, String nom, String prenom, Adresse adress, ArrayList<Element> panierlist) {
		super(cin, nom, prenom, adress);
		this.setPanierlist(panierlist);
	}
	public Client(String cin, String nom, String prenom, String governorat, int codepostal, ArrayList<Element> panierlist) {
		super(cin, nom, prenom, governorat, codepostal);
		panierlist=new ArrayList<Element>();
	}

	public ArrayList<Element> getPanierlist() {
		return panierlist;
	}

	public void setPanierlist(ArrayList<Element> panierlist) {
		this.panierlist = panierlist;
	}
	
	public Element trouverArticle (String ref) {
		
		for (Element e :panierlist) {
            if (e.equals(ref)) {
            	return e;
            }
		}
		return null;
	}
	public void ajouterAuPanier(Stock stock, String ref, long qte) {
		
        Element s = stock.trouverArticle(ref);
        if (s == null) { 
        	System.out.println("Article introuvable en stock.");
        	return; 
        	}
        Element p = trouverArticle(ref);
        int x = (int) ((p == null) ? 0 : p.getQuantite());
        if (qte <= 0 || x + qte > s.getQuantite()) {
        	System.out.println("Quantité invalide ou insuffisante.");
        	return; 
        	}
        if (p != null) 
        { p.setQuantite(x + qte);}
        else {
        	panierlist.add(new Element(s.getArticle(), qte));
        	}
        System.out.println("Ajouté au panier."); }
	
	public void mettreAjourQuantite(String ref,long qte) {
		Element p = trouverArticle(ref);
        if (p == null) {
        	System.out.println("Article absent du panier."); 
        	}
        if (qte <= 0) {panierlist.remove(p);}
        else {
        	p.setQuantite(qte);
        }
	}
	public void supprimerArticle(String ref) {
        Element p = trouverArticle(ref);
        if (p != null) {
        	panierlist.remove(p);
        	}
        else {
        	System.out.println("Article absent du panier.");
        	}
        
        }
	 public void annulerCommande() {
		 panierlist.clear(); 
		 }
	    
	 @Override public String toString() {String s = "Client " + super.toString() + "\nPanier :\n";
	 for (Element e : panierlist) s += e + "\n";
	        return s; 
	        }
	 public void afficherMonpanier() {
		 ArrayList<Element> monpanier =getPanierlist();
		 System.out.println(monpanier);
	 }
	 public void afficherStockCroissant(Stock stock) {
		 stock.afficherCroissant();
	 }
	 public void afficherStockDecroissant(Stock stock) {
		 stock.afficherDecroissant();
	 }
	 public void finaliserCommande(Stock stock) {
	        if (panierlist.isEmpty()) {
	        	System.out.println("Panier vide.");
	        }
	        double total = genererFacture();
	        System.out.println("Total de l'achat : " + total + " DT");
	        for (Element e : panierlist) stock.supprimerArticle(e.getReferenceArticle());
	        panierlist.clear(); 
	        }
	 public double genererFacture() {
	        double total = 0;
	        String facture="facture : ";
	        for (Element e : getPanierlist()) {
	            total += e.getPrixArticle() * e.getQuantite();
	            facture += e.getReferenceArticle() + "\t" + e.getQuantite() + "\t" + e.getPrixArticle() + "\n";
	        }
	        facture += "\n total : " + total;
	        return total; 
	        }
	    
}