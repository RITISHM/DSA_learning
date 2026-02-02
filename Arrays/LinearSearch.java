import java.util.*;
public class LinearSearch {
  public static int Lenearsearch(int nums[],int key){
    for (int i =0; i<nums.length;i++){
      if (nums[i]==key)
      return i;
    }
    return -1;
  }
  public static void main(String args[]){
    Scanner scan= new Scanner(System.in);
    int num[]=new int[10];
    int key;
    for (int i =0;i<num.length;i++){
      System.out.print("enter the num "+i+":");
      num[i]=scan.nextInt();
    }
    System.out.print("Enter the key: ");
    key=scan.nextInt();
    System.out.println(Lenearsearch(num,key));
    

  }
  
}
