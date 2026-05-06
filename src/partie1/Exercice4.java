package partie1;
import java.util.Scanner;
public class Exercice4 {

	public static void main(String[] args) {
		Scanner mn =new Scanner(System.in);
		  System.out.println("entrer element");
		int numbre=mn.nextInt();
		int i=1;
		int somme=0;
		while(i<=numbre) {
			somme=somme+i;
			i++;
		}
System.out.println("la somme est :"+somme);
	}

}
