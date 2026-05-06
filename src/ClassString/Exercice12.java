package ClassString;
import java.util.Scanner;
public class Exercice12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner ( System .in) ;
		System.out.println("entrer la chaine :");
		String chain = sc. nextLine () ;
		int compteur = 0;
		
		for ( int i = 0; i < chain. length () ; i ++) {
		char chaine = chain.charAt(i);
		if (chaine == 'a' || chaine == 'e' || chaine == 'i' || chaine == 'o' || chaine == 'u' || chaine == 'y') {

		compteur ++;
		}
		}
		System .out. println (" Voyelles = " +compteur) ;
			}
		}
	


