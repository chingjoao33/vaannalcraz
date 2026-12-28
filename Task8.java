public class Task8 {
       public static int calculateSum (int... numbers) {
        int total = 0;

        for (int num : numbers) {
            int sum =0;

            for (int n =1; n <= num; n++) {
                sum +=n;
            }
            System.out.println( "Sum of 1 to  " + num + " = " + sum);

            total += sum;

        }
        return total;

       }

     public static void main(String[] args) {

        int result = calculateSum(4,5,10);
        //int result = calculateSum(10,20,30,40,50);
        System.out.println("Total = "   + result);
    }
}
 
//Using varargs and Cumulative sum calculations