// Create a variable distanceInKm, assign a value, and convert it to meters.
import java.util.*;
public class distance {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Ente the distance in Killometers:");
        float distanceInKm = sc.nextFloat();
        float distanceInMeters = distanceInKm * 1000;
        System.out.println("Distance in Meters: " + distanceInMeters);

    }
}