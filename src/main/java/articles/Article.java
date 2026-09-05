package articles;

import java.util.Objects;

public abstract class Article {
	protected String  code  ;
	protected String  nom  ;
	protected float  prixUnitaire;
	public Article(String code, String nom, float prixUnitaire) {
		this.code = code;
		this.nom = nom;
		this.prixUnitaire = prixUnitaire;
	}
	
	public abstract double calculerPrix(float qte);
	
	@Override
	public String toString() {
		return  code + "  " + nom + "  " + prixUnitaire ;
	}
	@Override
	public int hashCode() {
		return Objects.hash(code);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Article other = (Article) obj;
		return Objects.equals(code, other.code);
	}
	

	

}
