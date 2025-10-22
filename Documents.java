package tp6;

public class Documents {
	protected String titre;
	protected int numero;
	protected int nbpages;
	public Documents(String titre,int numero,int nbpages) {
		this.titre=titre;
		this.numero=numero;
		this.nbpages=nbpages;
	}
	public String toString() {
		return titre+numero+nbpages;
	}

}
