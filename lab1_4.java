import java.util.*;
public class lab1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int num = sc.nextInt();
        int i,d,r=0;
        for(i=num;i>0;i=i/10)
        {
            d=i%10;
            r=r*10+d;
        }
        if(num==r)
            System.out.println("Palindrome number");
        else
            System.out.println("Not Palindrome number");
    }
}
