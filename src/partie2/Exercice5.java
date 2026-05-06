package partie2;
import java.util.Scanner;
public class Exercice5 {
public static void main(String[]arg) {
	Scanner sc=new Scanner(System.in);
	  System.out.println("entrer element");
		int numbre=sc.nextInt();
		int[] table =new int[numbre];
		for(int i=0;i<numbre;i++) {
			table[i]=sc.nextInt();
		}
		System.out.println("les element de tableau sont :");
		for(int i=0;i<numbre;i++) {
			System.out.println(table[i]);
		}

}
}
