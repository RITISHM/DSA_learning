class FindMaxElement{

  0public static int max(int []arr,int start,int end){
    if (end==start)return arr[end];
    int mid =start+(end-start)/2;
    int a=max(arr,start,mid);
    int b=max(arr,mid+1,end);
    return Math.max(a,b);
  }


  public static void main (String []args){
     int [] arr={3,4,2,1};
     System.out.println(max(arr,0,arr.length-1));
  }
}