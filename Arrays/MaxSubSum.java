// Method 1 : Brute force 

// public class MaxSubSum {
//   public static void main(String [] args){
//   int max=Integer.MIN_VALUE,sum=0;
//   int arr[]=new int[5];
//   arr=new int []{1,2,3,4,5};
//   for(int i =0;i<arr.length;i++){
//     for (int j=i;j<arr.length;j++){
//       for (int k=i;k<=j;k++){
//       sum+=arr[k];
//       }
//       if (max<sum){
//         max=sum;
//       }
//       sum=0;
//     }
//   }
//   System.out.println(max);
//   }
// }


//Method 2 prfix method 

public class MaxSubSum{
  public static void main (String []args){
    int max=Integer.MIN_VALUE,sum=0;
    int arr[]=new int[5];
    int prefix[]=new int [5];
    arr=new int []{1,2,3,4,5};
  }
}