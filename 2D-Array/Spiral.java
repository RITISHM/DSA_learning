public class Spiral {
  public static void main (String [] args){
int matrix[][] = {
    {1,  2,  3},
    {4,  5,  6},
    {7,  8,  9},
    {10, 11, 12},
    {13, 14, 15}
};

    int sc=0,sr=0,ec=2,er=4;
    while(sc<=ec&&sr<=er){
      //print top
      for (int i=sc;i<=ec;i++){
        System.out.print(matrix[sr][i]+" ");
      }

      //print right
      for (int i=sr+1;i<=er;i++){
        System.out.print(matrix[i][ec]+" ");
      }

      //print bottom
      if (sr<er)    //imp if this is not there then it will print extra vals
        {for (int i=ec-1;i>=sc;i--){
          System.out.print(matrix[er][i]+" ");
        }}

      //print left 
      if (sc<ec)   //imp if this is not there then it will print extra vals
        {
            for (int i=er-1;i>sr;i--){
          System.out.print(matrix[i][sr]+" ");
        }
      }
      sr++;sc++;ec--;er--;
    }
    
  }
  
}
