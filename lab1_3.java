import java.util.*;
public class lab1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter day number:");
        int dn = sc.nextInt();
        if(dn==1)
            System.out.println("Sunday");
        else if(dn==2)
            System.out.println("Monday");
        else if(dn==3)
            System.out.println("Tuesday");
        else if(dn==4)
            System.out.println("Wednesday");
        else if(dn==5)
            System.out.println("Thursday");
        else if(dn==6)
            System.out.println("Friday");
        else if(dn==7)
            System.out.println("Saturday");
    }
}
