
	package partie1;
	import java.util.Scanner;
	public class Exercice1 {
	  public static void main(String[] args) {
		Scanner pa = new Scanner(System.in);
		
		 
		System.out.print("Entrez le nombre : ");
		 int nombre = pa.nextInt();
	    if (nombre > 0) {
	    System.out.println("Le nombre est Positif");
	    } 
	    else if (nombre < 0) {
		  System.out.println("Le nombre est Negatif");
		 } 
	    else {
	   System.out.println("Le nombre est Nul");
	    }       
	    pa.close();
	  }
	}


