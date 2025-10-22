package tp6;

public class Articles extends Documents{
	protected String nom;
	public Articles(String titre,int numero,int nbpages,String nom) {
		super(titre,numero,nbpages);
		this.nom=nom;
	}
	public String toString() {
		return nom+titre+numero+nbpages;
	}
}
