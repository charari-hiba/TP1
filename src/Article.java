
public class Article {

		private String nom;
		private double prix;
		
		
    public String getnom() {
    	return nom;
    }
    
    public double getprix() {
    	return prix;
    }
    
    
	public Article(String nom,double prix){
			this.nom=nom;
			this.prix=prix;
			
		}
		
	@Override
	public String toString() {
		return nom+" , prix :"+prix+" dh" ;
		
	}
		

}
