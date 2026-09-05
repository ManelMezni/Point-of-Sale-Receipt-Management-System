package articles;
import unites.*;
public class NonSubventionne extends Article {
	private UniteMesure unite ;

	public NonSubventionne(String code, String nom, float prixUnitaire, UniteMesure unite) {
		super(code, nom, prixUnitaire);
		this.unite = unite;
	}
	
	@Override
	public double calculerPrix(float qte) {
		double res ; 
		if(unite.getClass().getSimpleName().equals("Piece")) {
			res=qte*super.prixUnitaire;
		}else if(unite.getClass().getSimpleName().equals("Kilo")) {
			res=qte*super.prixUnitaire*0.98;
		}else {
			res=(qte/3+qte%3)*super.prixUnitaire;
		}
		return res;
	}
	
	@Override
	public String toString() {
		return super.toString() + " " + unite.getClass().getSimpleName();
	}
}
