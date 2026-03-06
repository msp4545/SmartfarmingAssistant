import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== AI Smart Farming Assistant =====");

        System.out.print("Enter Nitrogen level: ");
        int N = sc.nextInt();

        System.out.print("Enter Phosphorus level: ");
        int P = sc.nextInt();

        System.out.print("Enter Potassium level: ");
        int K = sc.nextInt();

        System.out.print("Enter Soil pH: ");
        double ph = sc.nextDouble();

        String crop = CropRecommender.recommend(N,P,K,ph);
        System.out.println("Recommended Crop: " + crop);

        sc.nextLine();

        System.out.print("\nEnter pest observed: ");
        String pest = sc.nextLine();
        PestAdvisor.getSolution(pest);

        System.out.print("\nEnter city for weather data: ");
        String city = sc.nextLine();
        WeatherService.getWeather(city);

        System.out.println("\nSatellite Crop Health Analysis:");
        NDVIanalyser.analyze();

        OrganicAdvisor.tips();

        sc.close();
    }
}