package ClassString;
import java.util.Scanner;
public class Exercice13 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);	
	System.out.println("la chaine :");
	String chaine =sc.nextLine();
	String inverce="";
	for(int i=chaine.length()-1;i>=0;i--) {
		inverce=inverce+chaine.charAt(i);
	}
	System.out.println(inverce);
	}

}
