package com.bankManagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class MainManagement {

	public static void main(String[] args) {
		
		
		try (Connection conn = Database.getConnection()){
			String sql = "SELECT numero, solde, type FROM compte ";
			Statement stmt = conn.createStatement();
			ResultSet rs =  stmt.executeQuery(sql);
			
			 while (rs.next()) {
	                int numero = rs.getInt("numero");
	                double solde = rs.getDouble("solde");
	                String type = rs.getString("type");

	                System.out.println("Numéro: " + numero + ", Solde: " + solde + ", Type: " + type);
		}}catch(Exception e ) {
			e.printStackTrace();
		}
		
		
		compteCourant compte1 = new compteCourant(101, 500);
		compteEpargne compte2 = new compteEpargne(102, 1000);
		
		Scanner scanner = new Scanner(System.in);
		
		while(true) {
		System.out.println("Bienvenue a banque de france ");
		System.out.println("1.Voir le compte");
		System.out.println("2.Depot");
		System.out.println("3.Retrait");
		System.out.println("4.Voir le solde");
		System.out.println("5.Voir le interet ajouter sur solde ");
		System.out.println("6.quitter");
		int choice = scanner.nextInt();
		switch (choice) {
		case 1 : 
			System.out.println("Voici votre compte " + compte1.getSolde());
			System.out.println("Compte epargne " + compte1.getSolde());
			break;
		case 2 : 
			System.out.println("Montant du dépôt : ");
	        double depot = scanner.nextDouble();
	        compte1.depot(depot); 
	        break;
		case 3:
	        System.out.println("Montant du retrait : ");
	        double retrait = scanner.nextDouble();
	        compte1.retrait(retrait);
	        break;
	    case 4:
	        System.out.println("Solde compte courant : " + compte1.getSolde());
	        System.out.println("Solde compte épargne : " + compte2.getSolde());
	        break;
	    case 5:
	        compte2.calculInteret(); 
	        break;
	    case 6:
	        System.out.println("Au revoir !");
	        scanner.close();
	        System.exit(0);
		
		

	}}}

}
