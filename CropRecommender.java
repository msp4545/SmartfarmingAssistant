public class CropRecommender {

    public static String recommend(int N,int P,int K,double ph) {

        if(N>80 && P>60 && K>60 && ph>=5.5 && ph<=7)
            return "Rice";

        if(N<50 && P>40 && ph>=6 && ph<=7.5)
            return "Wheat";

        if(K>70)
            return "Sugarcane";

        if(N>60 && P>40)
            return "Maize";

        return "Millets";
    }
}
