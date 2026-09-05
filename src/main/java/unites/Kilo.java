package unites;

/**
 * Priced by weight, with a 2% discount (matches NonSubventionne.calculerPrix).
 */
public class Kilo implements UniteMesure {
	@Override
	public double calculer(float prixUnitaire, float quantite) {
		return quantite * prixUnitaire * 0.98;
	}
}
