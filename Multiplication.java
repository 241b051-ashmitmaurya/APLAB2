
public class Multiplication {
    public void printTable(int number, int limit) {
        System.out.println("Multiplication Table of " + number);
        for (int i = 1; i <= limit; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}
