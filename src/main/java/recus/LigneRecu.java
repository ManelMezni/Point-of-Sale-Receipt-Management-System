package recus;
import articles.*;
public class LigneRecu {
	private Article article;
	private float qte ; 
	private double totalLigne;
	public LigneRecu(Article article, float qte) {
		this.article = article;
		this.qte = qte;
		calculerTotalLigne();
	}
	public Article getArticle() {
		return article;
	}
	public void setTotalLigne(double totalLigne) {
		this.totalLigne = totalLigne;
	}
	public double getTotalLigne() {
		return totalLigne;
	}
	
	private void calculerTotalLigne() {
		totalLigne=article.calculerPrix(qte);
		
	}
	@Override
	public String toString() {
		return String.format( "%s    %.2f    %.2f", article,qte,getTotalLigne());
	}

}
