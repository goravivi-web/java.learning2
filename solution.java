public class app {
    public static void main(String[] args) {
        int firstThreshold1 = 1_0000;
        int secondThreshold = 25_000;
        int income = 50;

        double taxRate;
        if (income < firstThreshold1) {
            taxRate = 2.5;
        } else if (income < secondThreshold) {

        } else {
            System.out.println("taxRate %.2f %%,6.7");

        }
    }
}
