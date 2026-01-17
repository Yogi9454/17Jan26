import java.util.Scanner;

public class Palindrome {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the number: ");
        int num = input.nextInt();

        int ori = num;
        int reversed = reverseNum(num);

      if (ori == reversed) {
        System.out.println("Palindrome");
        
      }else{
        System.out.println("Not Palindrome");
      }





    }
       public static int reverseNum(int num){
           int result = 0;

           while (num > 0) {
            int remainder = num % 10;
            result = result * 10 + remainder;
            num = num / 10;
            

           }
           
         return result;
       }

}
