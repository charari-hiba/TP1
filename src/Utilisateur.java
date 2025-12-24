
public class Utilisateur {

	private String nom;
	private static int compteurut=0;
	
	public Utilisateur(String nom) {
		this.nom=nom;
		compteurut++;
	}
	
	public static int getcompteurut() {
		return compteurut;
	}
}
