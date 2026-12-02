package techStoree;

public class Administrateur extends Personne {
	
    private Stock stock;
    
    public Administrateur(String cin, String nom, String prenom, Adresse adress, Stock stock) {
		super(cin, nom, prenom, adress);
		this.stock = stock;
	}
    
	public Administrateur(String cin, String nom, String prenom, String governorat, int codepostal, Stock stock) { 
    	super( cin, nom, prenom, governorat,codepostal); 
    	stock = new Stock(); 
    	}
	
    public Stock getStock() {
    	return stock;
    	} 
    
    public void setStock(Stock stock) {
    	this.stock = stock; 
    	}
    
    public void ajouterArt(Element e, int qte) {
        stock.ajouterArticle(e,qte); 
        }
    
    public boolean modifierArticle(String ref, String nom, double prix, int qte) {
        Element e = stock.trouverArticle(ref);
        if (e == null) return false;
        e.getArticle().setNom(nom); e.getArticle().setPrix(prix); e.setQuantite(qte);
        return true;
        }
    
    public void supprimerArt(String ref) { 
    	stock.supprimerArticle(ref);
    	}
    
    public void afficherStock() { 
    	System.out.println(stock);
    	}
    
    @Override public String toString() { return "Administrateur " + super.toString() + "\nStock :\n" + stock; }
}
