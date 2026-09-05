package unites;

/**
 * Priced by packs of three (matches NonSubventionne.calculerPrix).
 */
public class PaquetDeTrois implements UniteMesure {
	@Override
	public double calculer(float prixUnitaire, float quantite) {
		return (quantite / 3 + quantite % 3) * prixUnitaire;
	}
}
