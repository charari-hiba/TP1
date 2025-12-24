
public class Panier {
	
	private Article[] article;
	private int nombrearticles;
	
	public Panier() {
		this. article=new Article[5];;
		this.nombrearticles=0;
		
	}
	
	public void ajouterarticle(Article artc) {
		if(article.length>nombrearticles) {
			article[nombrearticles]=artc;
			nombrearticles++;
		}else {
			System.out.println("panier plein !!");
		}
		
	}
	
	public double calculertotal() {
		double total=0;
		for(int i=0;i<nombrearticles;i++) {
			total+=article[i].getprix();
		}
		return total;
	}
	
	
	public void  affichepanier() {
		for(int i=0;i<nombrearticles;i++) {
			System.out.println("article "+(i+1)+" : "+article[i]);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
