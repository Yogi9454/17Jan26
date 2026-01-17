import java.util.Scanner;

public class revereNum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Please Eneter the number = ");
        int num = input.nextInt();


    int result = 0;
    
    while (num > 0) {
        int remainder = num % 10; //4
        result = result * 10 + remainder;
        num = num / 10;
        
    }

    System.out.println(result);


    }
    
    

    
}
