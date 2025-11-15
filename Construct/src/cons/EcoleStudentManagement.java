package cons;

import java.util.Scanner;


public class EcoleStudentManagement {
	
	
	public static void main(String[]args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Veuillez rentrez le name ");
		String name = scn.nextLine();
		System.out.println("Entrez le id ");
		int id =scn.nextInt();
		System.out.println("Entrez age : ");
		int age = scn.nextInt();
		System.out.println("Entrez marks : ");
		int marks = scn.nextInt();
		System.out.println("Entrez money : ");
		double money = scn.nextDouble();
		System.out.println("Entrez input money : ");
		double inputMoney = scn.nextDouble();
		System.out.println("Entrez la id de campus : ");
		int CampusId = scn.nextInt();
		Student student1  = new Student(name, id,age,marks,money, inputMoney);
		Ecole campus1 = new Ecole(CampusId);
		campus1.SetCampusId(CampusId);
		System.out.println(student1.name);
		System.out.println(student1.id);
		System.out.println(student1.age);
		System.out.println(student1.marks);
		System.out.println(campus1.getCampusId());
		System.out.println(student1.getMoney() );
		System.out.println(student1.getInputMoney() );
		System.out.println(student1.AddMoney());
	}
}
