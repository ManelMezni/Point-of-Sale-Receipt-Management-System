package recus;

import java.util.Arrays;
import articles.*;
import unites.*;
import unites.UniteMesure;

public class Recu {
	private LigneRecu[] lignes=new LigneRecu[200] ; 
	private double totale;
	
	private void calculerTotalLigne() {
		this.totale=0;
		for(int i=0;i<lignes.length;i++) {
			if(lignes[i]!=null) {
					
				this.totale+=lignes[i].getTotalLigne();
				
			}
		}
		
	}
	
	public boolean ajouterLigne(LigneRecu lig) {
		for(int i=0;i<lignes.length;i++) {
			if(lignes[i]==null) {
				lignes[i]=lig;
				calculerTotalLigne();
				return true;
			}
		}
		return false;
	}
	
	@Override
	public String toString() {
		StringBuilder s = new StringBuilder("Code Nom  PU  Unite   Quantite   TotalLigne \n");
		for(int i=0;i<lignes.length;i++) {
			if(lignes[i]!=null){
				s.append(lignes[i]);
				s.append("\n");
			}
		}
	
		return s.toString()+String.format("%s %.2f","totale" ,this.totale);
	}
	
	public void supprimerLigne(Article p) {
		for(int i=0;i<lignes.length;i++) {
			if(lignes[i].getArticle().equals(p)) {
				lignes[i]=null;
				calculerTotalLigne();
				break;
			}
		}
	}

	public static void main(String[] args) {
		
			UniteMesure kilo = (prix, qte) -> qte * prix * 0.98;
			UniteMesure PaquetDeTrois = (prix, qte) -> (qte/3+qte%3) * prix;
			Article a1 = new NonSubventionne("123", "Sucre", 0.95f, kilo);
			Article a2=new NonSubventionne("123","sucre",1.20f,PaquetDeTrois);

		//Article a1=new NonSubventionne("123","sucre",0.950f,new Kilo());
		//Article a2=new NonSubventionne("123","sucre",1.20f,new PaquetDeTrois());
		Recu r =new Recu();
		   r.ajouterLigne(new LigneRecu(a1, 2.5f));
	        r.ajouterLigne(new LigneRecu(a2, 6));
	        System.out.println(r);
	}
}
