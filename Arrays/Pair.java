public class Pair {
  public static void main(String[] args){
    int arr []={1,2,3,4,5};
    int total=0;
    for (int i =0;i<arr.length-1;i++){
      for (int j=i+1;j<arr.length;j++){
        System.err.println("("+arr[i]+","+arr[j]+")");
        total+=1;
      }
    }
    System.out.println(total);
  }
}
