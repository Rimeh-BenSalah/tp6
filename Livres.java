package tp6;

public class Livres extends Articles{
	private String editeur;
	public Livres(String titre,int numero,int nbpages,String nom,String editeur) {
		super(titre,numero,nbpages,nom);
		this.editeur=editeur;
	}
	public String toString() {
		return nom+titre+numero+nbpages+editeur;
	}
	public String getEditeur() {
		return editeur;
	}
	public void setEditeur(String editeur) {
		this.editeur=editeur;
	}

}
