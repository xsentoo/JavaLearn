package com.bankManagement;

public abstract class CompteManage {
	private int numero;
	private double solde;
	
	
	public CompteManage(int numero, double soldeInitial) {
		this.numero=numero ;
		this.solde=soldeInitial;
	}
	
	public void depot(double montant) {
		this.solde += montant;
		System.out.println("Depot de " + montant + "nouveau solde : "+solde);
		
	}
	public void retrait(double montant) {
		if (this.solde >= montant) {
			this.solde -=montant;
			System.out.println("Retrait de " + montant + " nouveau solde : " + solde);
			
		}else {
			System.out.println("Solde insuffisant ");
		}
	}
	
	public double getSolde() {
		return solde;
	}
	
	
}


class compteCourant extends CompteManage{
public compteCourant(int numero, double soldeInitial) {
		super(numero, soldeInitial);
		
	}

public void calculInteret() {
		
	}
}

class compteEpargne extends CompteManage{

	public compteEpargne(int numero, double soldeInitial) {
		super(numero, soldeInitial);
	}
public void calculInteret() {
		
	
	double interet = getSolde()*0.03;
	depot(interet);
	System.out.println("Intérêt ajouté : " + interet);
}
	
	
}