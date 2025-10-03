import java.util.Scanner;
public class swap_two_numbers{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        System.out.println("Enter b:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        swap();
        
    }
     static void swap( a, b) {
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("a="+a+"b="+b);
        
    }
}