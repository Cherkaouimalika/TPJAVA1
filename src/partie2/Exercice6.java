package partie2;
import java.util.Scanner;
public class Exercice6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		  System.out.println("entrer element");
		int [] table = new int [10];
		
		for (int i=0; i<10;i++) {
			System.out.println("entrer i :"+ i);
			table[i]=sc.nextInt();
		}
		  System.out.println("entrer element CHERCHER");
		  int numbre = sc.nextInt();
		for (int i=0; i<10;i++) {
	if(table[i]==numbre) {
		System.out.println("la position de numbre est:"+ i);
	}
	}
}
	}


