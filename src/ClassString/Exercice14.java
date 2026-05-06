package ClassString;
import java.util.Scanner;
public class Exercice14 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("la chaine :");
		String chaine=sc.nextLine();
		String inverce="";
		
		for (int i=chaine.length()-1;i>=0;i--) {
			inverce=inverce+chaine.charAt(i);
		}
		if(chaine.equals(inverce)) {
			System.out.println("palindrome");
			
		}else
			System.out.println("n'est pas palindrome");
	}

}
