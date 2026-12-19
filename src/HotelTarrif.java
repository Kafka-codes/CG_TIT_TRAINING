import java.util.Scanner;

public class HotelTarrif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type(S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season(Y/S): ");
        String season = sc.next();

        System.out.print("Weekend? (Y/N): ");
        String weekend = sc.next();

        System.out.print("Breakfast?(Y/N): ");
        String breakfast =sc.next();

        double rate = 0;
        if(room=='S'){
            rate = 2500;
        }
        else if(room=='D'){
            rate = 4000;
        }
        else if(room=='U'){
            rate = 7000;
        }
        else{
            System.out.println("Invalid room type");
            sc.close();
            return;
        }
        if(season.equalsIgnoreCase("Y")){
            rate = rate + (rate*0.25);
        }

        if(weekend.equalsIgnoreCase("Y")){
            rate = rate + 500;
        }

        if(breakfast.equalsIgnoreCase("Y")){
            rate = rate + 350;
        }

        double total = rate * nights;
        System.out.printf("Nightly Rate: Rs %2f%n" , rate);
        System.out.printf("3-Night Total: Rs %2f%n", total);
        sc.close();
    }
}
