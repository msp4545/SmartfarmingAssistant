import java.util.Random;

public class NDVIanalyser {

    public static void analyze(){

        Random r = new Random();

        double nir = r.nextDouble();
        double red = r.nextDouble();

        double ndvi = (nir-red)/(nir+red);

        System.out.println("NDVI value: "+ndvi);

        if(ndvi>0.5)
            System.out.println("Crop health: Excellent");

        else if(ndvi>0.2)
            System.out.println("Crop health: Moderate");

        else
            System.out.println("Crop health: Poor");
    }
}