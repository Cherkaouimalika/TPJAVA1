package partie1;
import java.util.Scanner;
public class Exercice2 {

	public static void main(String[] args) {
		Scanner pa =new Scanner(System.in);
		System.out.println("entrer l'element");
		int x=pa.nextInt();
		int y=pa.nextInt();
		int z=pa.nextInt();
		int max=y;
		if(x>y && x> z) {
		   max=x;
		   System.out.println("le maximum est:"+x);
		}
		if(y>x && y>z) {
			max=y;
			 System.out.println("le maximum est:"+y);
		}
	    if(z>x &&z>z) {
	    	max=z;
	    	 System.out.println("le maximum est:"+z);
	    }
	pa.close();
	
	}

}
