package tp6;

public class Periodiques extends Documents{
	private String frequence;
	public Periodiques(String titre,int numero,int nbpages,String frequence) {
		super(titre,numero,nbpages);
		this.frequence=frequence;
	}
	public String toString() {
		return titre+numero+nbpages+frequence;
	}
	public String getFrequence() {
		return frequence;
	}
	public void setFrequence(String frequence) {
		this.frequence=frequence;
	}
}
