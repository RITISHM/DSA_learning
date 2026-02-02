public class BinerySearch{
  static int Search(int arr[],int key){
    int start=0,end=arr.length-1;
    int mid=(end-start)/2+start;;
    while (mid>start && mid<end){
      
      if (key==arr[mid]){
        return mid;
      }
      else if (key<arr[mid]){
        end=mid;
      }
      else if (key>arr[mid]){
        start=mid;
      }
      mid=(end-start)/2+start;
      System.out.println("loop runned"+mid);
    }
    return -1;
  }
  public static void main (String args[]){
    int arr[]={1,3,5,7,8,12,15};
    System.out.println(Search(arr,12));
  }
}