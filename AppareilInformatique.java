package techStoree;

public abstract class AppareilInformatique extends Article implements Garantissable{
	double resolutionEcran,
	String processeur,
	long ram,
	SystemeExploitation systemeSxploitation ,

}
public AppareilInformatique(int id,String nom,double prix,double resolutionEcran,String processeur,long ram,SystemeExploitation systemeExploitaion) {
	super(id, nom, processeur, prix);
	this.resolutionEcran = resolutionEcran;
	this.processeur = processeur;
	this.ram = ram;
	this.systemeExploitaion = systemeExploitaion; 
} 
@Override 
public abstract int garantirAppareil(); 
