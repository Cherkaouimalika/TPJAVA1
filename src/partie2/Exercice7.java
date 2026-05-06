package partie2;
import java.util.Scanner;

public class Exercice7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("entrer le nombre:");
		int numbre =sc.nextInt();
		int [] tabl=new int[numbre];
	
		for (int i=0;i<numbre;i++) {
			System.out.println("entrer element:");
			 tabl[i]=sc.nextInt();
		}
		int max=tabl[0];
		for (int i=0;i<numbre;i++) {
			if(tabl[i] > max) {
				max=tabl[i];
			}
			
		}
		System.out.println("maximam :" +max)	;
		
		
		
		
		
	}

}
