import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your num1");
        BigInteger num1 = new BigInteger(sc.nextLine());
        System.out.println("Enter your num2");
        BigInteger num2 = new BigInteger(sc.nextLine());
        System.out.println("Enter your num3");
        BigInteger num3 = new BigInteger(sc.nextLine());
        System.out.println("Enter your CalculatorType");
        String type = sc.nextLine();
        UserInterface user1 = new User(num1.intValue(), num2.intValue(), num3.intValue(), type);

        System.out.println("Enter your num1");
        BigInteger re1 = new BigInteger(sc.nextLine());
        System.out.println("Enter your num2");
        BigInteger re2 = new BigInteger(sc.nextLine());
        System.out.println("Enter your num3");
        BigInteger re3 = new BigInteger(sc.nextLine());
        System.out.println("Enter your CalculatorType");
        String type1 = sc.nextLine();
        UserInterface user2 = new User(re1.intValue(), re2.intValue(), re3.intValue(), type);
        CalculatorInterface calculator=new Calculator();

        if (user1.getCalculatorType().equals("Add")) {
            AdderInterface add = new Adder();
            user1.setAdd(add);
            add.setUser(user1);
            System.out.println("Override");
            System.out.println(add.compute());
            System.out.println("Overload;");
            System.out.println(calculator.calculate(1));
            System.out.println(calculator.calculate(1, 2));
            System.out.println(calculator.calculate(1, 2, 3));

        } else if (user1.getCalculatorType().equals("Multi")) {
            MultiplierInterface multi = new Multiplier();
            user1.setMulti(multi);
            multi.setUser(user1);
            System.out.println("Override");
            System.out.println(multi.compute());
            System.out.println("Overload;");
            System.out.println(calculator.calculate(1));
            System.out.println(calculator.calculate(1, 2));
            System.out.println(calculator.calculate(1, 2, 3));
        } else {
            System.out.println("CANT FIND YOUR TYPE");
        }
        if (user2.getCalculatorType().equals("Add")) {
            AdderInterface add = new Adder();
            user2.setAdd(add);
            add.setUser(user2);
            System.out.println("Override");
            System.out.println(add.compute());
            System.out.println("Overload;");
            System.out.println(calculator.calculate(1));
            System.out.println(calculator.calculate(1, 2));
            System.out.println(calculator.calculate(1, 2, 3));

        } else if (user2.getCalculatorType().equals("Multi")) {
            MultiplierInterface multi = new Multiplier();
            user2.setMulti(multi);
            multi.setUser(user2);
            System.out.println("Override");
            System.out.println(multi.compute());
            System.out.println("Overload;");
            System.out.println(calculator.calculate(1));
            System.out.println(calculator.calculate(1, 2));
            System.out.println(calculator.calculate(1, 2, 3));


        } else {
            System.out.println("CANT FIND YOUR TYPE");
        }

    }
}