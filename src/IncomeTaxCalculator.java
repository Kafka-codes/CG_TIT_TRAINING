import java.util.Scanner;

public class IncomeTaxCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Taxable Income: ");
        double income = sc.nextDouble();

        double baseTax = 0;
        if (income > 300000) {
            baseTax += 0;
        }
        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;
        System.out.println("\n----- Income Tax Details -----");
        System.out.println("Annual Income : Rs. " + income);
        System.out.println("Base Tax      : Rs. " + baseTax);
        System.out.println("Cess (4%)     : Rs. " + cess);
        System.out.println("Total Tax     : Rs. " + totalTax);
        System.out.println("Net Income    : Rs. " + netIncome);

        sc.close();
    }
}
