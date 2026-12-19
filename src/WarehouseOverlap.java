import java.util.Scanner;

public class WarehouseOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter zone 1 coordinates:");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        System.out.println("Enter zone 2 coordinates: ");
        int x3 =sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int width = Math.min(x2,x4) - Math.max(x1,x3);
        int height = Math.min(y2,y4) - Math.max(y1,y3);

        if(width > 0 && height > 0){
            int area = height*width;
            System.out.println("Zone Overlap: Yes");
            System.out.println("Overlap area: "+area+"sq.m");
        }
        else{
            System.out.println("Zero Overlap");
            System.out.println("Overlap Area: 0sq.m");
        }
       sc.close();
    }
}
