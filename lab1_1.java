import java.util.*;
public class lab1_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter Name,Roll no,Section and branch");
        String name = input.nextLine();
        String roll_num = input.nextLine();
        String Sec = input.nextLine();
        String Bran= input.nextLine();
        System.out.println("The details received are:-");
        System.out.println("Name: " + name);
        System.out.println("Roll no: " + roll_num);
        System.out.println("Section: " + Sec);
        System.out.println("Branch: " + Bran);
    }
}
