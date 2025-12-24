
public class Voiture {
	
	private String modele;
	private String marque;
	private int annee;

public Voiture(String marque,String modele,int annee) {
	this.modele=modele;
	this.marque=marque;
	this.annee=annee;
}

public void afficherDetails() {
	System.out.println(" voiture :"+marque +" "+ modele+", Annee:"+annee);
	
}

public void setmarque(String ma) {
	marque=ma;
}
public String getmarque() {
	return marque;
}

public void setmodele(String mo) {
	modele=mo;
}
public String getmodele() {
	return modele;
}

public void setannee(int a) {
	annee=a;
}
public int getannee() {
	return annee;
}
}
