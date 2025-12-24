
public class PanierMain {

	public static void main(String[] args) {
		double t;
		Article article1=new Article("sac",300);
		Article article2=new Article("bracelet",700);
		Article article3=new Article("montre",1500);
		
		Panier panier=new Panier();
		
		panier.ajouterarticle(article1);
		panier.ajouterarticle(article2);
		panier.ajouterarticle(article3);

		panier. affichepanier() ;
		
		t=panier.calculertotal();
		System.out.println("total :"+t);	}

}	
