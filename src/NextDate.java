import java.util.Scanner;

public class NextDate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        boolean leapYear = (year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0);
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (leapYear) {
            daysInMonth[1] = 29;
        }
        if (day < daysInMonth[month - 1]) {
            day++;
        }
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%d",
                day, month, year);

        sc.close();
    }
}