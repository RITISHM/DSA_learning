import java.util.*;
public class swap_num {
  public static void main (String args[]){
    Scanner scan = new Scanner(System.in) ;
    int number1=scan.nextInt();
    int number2= scan.nextInt();
    number1=(number2-number1)+(number2=number1);
    
    System.out.println(number1+""+number2);

  }
}
