import java.util.*;
public class IO {
  public static void Search(int matrix[][],int key){
    for (int i =0;i<3;i++){
      for(int j=0;j<3;j++){
        if (key==matrix[i][j]){
          System.out.print("Element found at :("+i+" , "+j+")");
        }
      }
    }
  }
  public static void main (String []args){
    Scanner sc = new Scanner(System.in);

    int matrix[][] = new int [3] [3];
    for (int i = 0; i<3; i++){
      for (int j=0;j<3;j++){
        matrix[i][j]=sc.nextInt();
      }
    }
    for (int i =0;i<3;i++){
      for(int j=0;j<3;j++){
        System.out.print(matrix[i][j]+" ");
      }
      System.out.println();
    }
    Search(matrix, 3);
  }
}
