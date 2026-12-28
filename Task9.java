import static java.lang.Math.*;
import static java.lang.Math.addExact;
//import static java.lang.Math.subtractExact;
import static java.lang.Math.multiplyExact;
import static java.lang.Math.floorDiv;

// public class Task9{

//    public static int add(int a, int b) {
//        return addExact(a, b);
   // }

   // public static int subtract(int a, int b) {
   //    return subtract(a, b);
//}

  //  public static int multiply(int a, int b) {
  //      return multiplyExact(a, b);
  //  }

 //public static float divide(int a, int b) {
  //      return floorDiv(a, b);
 //   }

  //  public static void main(String[] args) {
  //      System.out.println("Addition:"  +add(5,17));
  //      System.out.println("Subratcion:"  +subtract(3,29));
 //       System.out.println("Multiplicatioin:"  +multiply(12,7));
   //     System.out.println("Division:"  + divide(3,33));

  // }
//}

public class Task9 {



public static int add(int a, int b) {
        return addExact(a, b);
    }

    public static int subtract(int a, int b) {
       return subtract(a, b);
    }

    public static int multiply(int a, int b) {
        return multiplyExact(a, b);
    }

 public static float divide(int a, int b) {
        return floorDiv(a, b);
 }

 public static void main(String[] args) {
    System.out.println("Addition:"   +add(29,29));
  //  System.out.println("Subtraction"  +subtract(5, 5));
    System.out.println("Multiplication:"  +multiply(7,12));
    System.out.println("Division:"  +divide(20,5));
 }



}