package unites;

/**
 * Priced per unit, no discount (matches NonSubventionne.calculerPrix).
 */
public class Piece implements UniteMesure {
	@Override
	public double calculer(float prixUnitaire, float quantite) {
		return quantite * prixUnitaire;
	}
}
