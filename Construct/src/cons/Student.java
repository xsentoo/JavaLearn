 package cons;

import java.util.Scanner;

public class Student {
	
	
String name; 
int  id;
int age;
int marks;
private double money;
private double	inputMoney;
Student(String l , int a, int b, int c , double d , double h){
	name = l;
	id = a;
	age = b;
	marks = c;
	money=d;
	inputMoney = h; 
	

	
}

double AddMoney() {
	return money+=inputMoney;
	
}

double getMoney(){
	return money ; 
}

double getInputMoney() {
	return inputMoney;
}


}


