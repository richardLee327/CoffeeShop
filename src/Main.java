import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Number of lattes:");
        int latteCount = scan.nextInt();
        System.out.println("Price per latte:");
        double lattePrice = scan.nextDouble();
        System.out.println("Tip amount:");
        double tip = scan.nextDouble();

        double total = latteCount * lattePrice + tip;
        System.out.println("Total: $" + total);

//Research findings:
//        double x = 5; //it works! because integers are also decimals ex: 5=5.0
//        int y = 5.5; //it does work! decimals are different than integers
//        System.out.println(y);

        System.out.println("\n--- Experiment1: Integer Division ---");
        System.out.println("How many cookies?");
        int cookies = scan.nextInt();
        System.out.println("How many kids?");
        int kids = scan.nextInt();

        double cookiesPerKid = (double) cookies/kids;
//        int cookiesPerKid = cookies/kids;
        System.out.println("Each kid gets: " + cookiesPerKid + " cookies");

        System.out.println("\n--- Experiment 2: Bonus Points ---");
        int loyaltyPoints = 10;
        System.out.println("Points: " + loyaltyPoints);
        loyaltyPoints += 5; //add 5
        System.out.println("After bonus: " + loyaltyPoints);
        loyaltyPoints *= 2; //double for weekend promo
        System.out.println("After promo: " + loyaltyPoints);

        int a = 5;
        int b = 5;
        int c = ++a; //preincrement
        int d = b++; //postincrement
        System.out.println("c = " + c + ", a = " + a);
        System.out.println("d = " + d + ", b = " + b);
        // The order of evaluation is important!!!

        double itemPrice = 3.99;
        int quantity = 2;
        double subtotal = itemPrice * quantity;

//        int roundedPrice = subtotal; //BUG
        int roundedPrice = (int) subtotal; //casting!!! round to the nearest hundredth (truncates decimal)
        //this works because you use casting, meaning that the original subtotal is converted to integer
        //this converted integer "subtotal" now can be stored inside roundedPrice, which is defined to only accept integers

        System.out.println("rounded total: " + roundedPrice);

        int testing1 = (int)3.99;
        long testing2 = Math.round(3.99);
        int testing3 = Math.round(3.99f); //making double into a float.
        System.out.println(testing1);
        System.out.println(testing2);
    }
}

/*
REFLECTION QUESTIONS:
1. when you store a double in an int, it won't work unless you use the casting method. This method truncates the
decimal points instead of rounding it up
2. 5/2 give 2 not 2.5 because Java treats it like default integer division, so it will truncate the decimal
points. Use casting (double) if you want to obtain 2.5
3. Explicit casting is used manually to change the type of a value, so it can be stored into a certain variable.
It is converted automatically when you assign the small primitive type to the big primitive type. For example,
when you double an integer, it automatically changes.
4. When writing loops, it is easy to have a bug if you cannot distinguish the differene between ++x and x++,
as the value it returns will be different, and will react to the condition differently.
5. What thing that I am surprised the most is how precise and a little bit complicated in handling numbers. You
have to first correctly declare its type, then use it to store values. Unlike Python where the system
automatically classify what type of numbers (whether int or float) it is. Also, when you perform integer division,
the result will be integer as well, unless you use casting. This is a very new concept to me, and I have to pay
more attention when writing Java codes.
 */