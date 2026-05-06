package partie1;
import java.util.Scanner;
 public class Exercice3 {
 public static void main(String[] args) {
  Scanner Pc=new Scanner(System.in);
  System.out.println("entrer element");
  int numbre = Pc.nextInt();
 
  for(int i=1;i<11;i++) {
	System.out.println(numbre*i);
}
}
}