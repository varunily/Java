import java.math.BigInteger;

public class Eureka {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        int v =26;//
        int N =69;
        int B =v+N;
        System.out.println(B);
        //sumoffloat(); // calling code
        float f1 = 72.34F;
        float f2 = 39.44F;
        System.out.println("sum of the floats f1 and f2 is sum"+sumoffloat(f1,f2));
//        System.out.println("sum of the floats f1 and f2 is sum"+sumoffloat(f3,f4));

        double d1 = 22.34; // int, float,double are the primitive data type
        double d2 = 33.44;
        System.out.println("product of double"+(d1*d2));

        boolean b1 = true;
        //b1 = false;
        System.out.println("value of the =" +b1);

        String  x = "ADITYA";
        String y ="SIR";
        System.out.println(x+ " " +y);
        System.out.println("concatStrings of th botn strings x and y is " +x+ " " +y);
        System.out.println(concatStrings(x,y));
        char firstChar ='x'; // camel case -foisrt noun is lower case and second noun is upper case
        char secondChar ='y';

        System.out.println(firstChar +secondChar);
        // instantiated a reference variable called apple stock of the type stock
        //assigning applestocks reference

        playiingwithobjects(); // extracted the method for the stocks
/**
 * this method returns the sum of 2 float numbers --JavaDoc
 * return float sum of the given float input
 */
// method overloading

//    private static float sumoffloat(float f3, float f4) {
//            float f3 = 72.34F;
//            float f4 = 39.44F;
//            return f1+ f4;
//        }
    }

    private static void playiingwithobjects() {
//        stocks appleStocks= new stocks(); // default constructor was called
//        appleStocks.setTickerSymbol("AAPL");
//        appleStocks.setTickerName("APPLE Inc");
//        appleStocks.setSectorID(34);
//        appleStocks.setSubsectorID(176);
        stocks appleStocks = new stocks("AAPL","APPLE INC",34,176);
        BigInteger applemarketcap = new BigInteger("34000000000000000");
        appleStocks.setMarketCap(applemarketcap);
        appleStocks.setCurrentRatio(3.83);
//        appleStocks.tickerSymbol="AAPL";// values being set into instance variable tickersymbol
//        appleStocks.tickerName="Apple Inc";
//        appleStocks.sectorID=34;
//        appleStocks.SubsectorID=176;
//        appleStocks.marketCap= new BigInteger("34000000000000");
//        appleStocks.currentRatio=2.54;
        System.out.println("here is the apple stock values are:-" +appleStocks.getTickerSymbol() + ",");

        stocks googleStocks= new stocks("GOOG", "aplhabet inc",36,176);
//        googleStocks.setTickerSymbol("GOOG");
//        googleStocks.setTickerName("GOOGLE");
//        googleStocks.setSectorID(34);
//        googleStocks.setSubsectorID(176);
        googleStocks.setCurrentRatio(1.83);
        BigInteger googmarketcap = new BigInteger("34000000000000000");
        googleStocks.setMarketCap(googmarketcap);
         System.out.println("output from somejunk static method is "+stocks.somejunkmethod("hello"));
//        googleStocks.tickerSymbol="GOOG";
//        googleStocks.tickerName="Google";
//        googleStocks.sectorID=34;
//        googleStocks.SubsectorID=176;
//        googleStocks.marketCap= new BigInteger("34000000000000");
        System.out.println("values "+googleStocks.getTickerSymbol()+",");
    }
    private static void testpassbyvaluereference(stocks stocks , double currentRatio) {
        stocks.setCurrentRatio(2.55);
        currentRatio = 6.5;
        System.out.println("current ratio is "+currentRatio);
    }

    private static float sumoffloat(float f1, float f2) {
//        float f1 = 22.34F;
//        float f2 = 33.44F;
        // System.out.println("sum of float values =" +(f1+f2));
        return f1+f2;
    }
    private static String concatStrings(String s1, String s2) {
        return s1+" "+s2;
    }
    private static double mutltipleDouble(double d1, double d2) {
        return d1*d2;
    }
}

