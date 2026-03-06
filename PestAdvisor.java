public class PestAdvisor {

    public static void getSolution(String pest){

        switch(pest.toLowerCase()){

            case "aphids":
                System.out.println("Aphids detected.");
                System.out.println("Spray neem oil.");
                break;

            case "caterpillar":
                System.out.println("Caterpillar detected.");
                System.out.println("Remove infected leaves.");
                break;

            case "whitefly":
                System.out.println("Whitefly detected.");
                System.out.println("Use sticky traps.");
                break;

            default:
                System.out.println("No major pest detected.");
        }
    }
}