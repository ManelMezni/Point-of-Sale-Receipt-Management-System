package articles;

public class Subventionne extends Article  {
	private String unite ;

	public Subventionne(String code, String nom, float prixUnitaire, String unite) {
		super(code, nom, prixUnitaire);
		this.unite = unite;
	}
	
	@Override
	public double calculerPrix(float qte) {
		return qte*super.prixUnitaire;
	}
	
	@Override
	public String toString() {
		return super.toString() + unite ;
	}
	public String getUnite() {
		return unite;
	}
	

}
