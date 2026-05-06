package MATRICE;
import java.util.Scanner;
public class Exercice8 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);	
    int[][] matrice = new int[3][3];
    for(int i=0;i<3;i++) {
    	for( int j=0; j<3;j++) {
    		System.out.println("la matrice[" +i+"] ["+j + "]=");
    		matrice[i][j]=sc.nextInt();
    	}
    }
    System.out.println("la matrice est :");
    for (int i=0;i<3;i++) {
    	 for (int j=0;j<3;j++) {
    		 System.out.println(matrice[i][j]);
    	 }
   System.out.println();
    }
    
	}

}
