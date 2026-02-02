public class arithmatic_operator {
  public static void main(String args[]){
    ///Binary Operator
    int a=10;
    int b=20;
    System.out.println("add "+(a+b));
    System.out.println("mul "+a*b);
    System.out.println("div "+a/b);
    System.out.println("sub "+(a-b));
    System.out.println("mod "+a%b);

    ////Unary Operators
    System.out.println("befor "+a);
    System.out.println("After (++a) "+(++a));
    a=10;
    System.out.println("before "+a);
    System.out.println("after (a++) "+(a++));
    System.out.println("after 1 step "+a);


    System.out.println("befor "+a);
    System.out.println("After (--a) "+(--a));
    a=10;
    System.out.println("before "+a);
    System.out.println("after (a--) "+(a--));
    System.out.println("after 1 step "+a);
  }  
}
