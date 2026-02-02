import java.util.*;

public class Array{
  public static void main(String args[]){
    int marks[] =new int [59];
    Scanner sc=new Scanner(System.in);
    marks[0]=sc.nextInt();
    marks[1]=sc.nextInt();
    marks[2]=sc.nextInt();
    for (int i=0;i<3;i++){
      System.out.println(marks[i]);
    }
  }
}