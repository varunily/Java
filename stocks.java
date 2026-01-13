import java.math.BigInteger;

/**
 * class that represents a real world stock being traded in the us stocks exchange
 * encapsulation is concept where in the instance variable of a class are made pric=vate and
 * access is restricted vin getter and setter methods
 */
public class stocks{
    // code in yje staic block runs only once, when the clas is engaged--either by calling a Static
    static{
        System.out.println("inside the static block in the stock class");
    }
// static methods are used  to implement functionality purely based on inputs or to provide utility functionality
    private static String junkvar="man";
    public static String somejunkmethod(String someInput){
        return junkvar+ someInput;
    }
    // this is a default constructor
    public stocks( String tickerSymbol, // instance variable
    String tickerName, int sectorID,int SubsectorID) {
        this.tickerSymbol=tickerSymbol;
        this.tickerName=tickerName;
        this.sectorID=sectorID;
        this.SubsectorID=SubsectorID;
    }

    String tickerSymbol; // instance variable
    String tickerName;
    BigInteger marketCap;
    int sectorID;
    int SubsectorID;
    double currentRatio;
    // getter and setter methods

    public String getTickerSymbol() {
        return tickerSymbol;
    }
//
//    public void setTickerSymbol(String tickerSymbolfromoutside) {
//        this.tickerSymbol = tickerSymbolfromoutside;
//    }

    public String getTickerName() {
        return tickerName;
    }

//    public void setTickerName(String tickerName) {
//        this.tickerName = tickerName;
//    }

    public BigInteger getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(BigInteger marketCap) {
        System.out.println(somejunkmethod(junkvar));
        this.marketCap = marketCap; //this.marketcap is instance variable ,market cap is a method parameter
    }

    public int getSectorID() {
        return sectorID;
    }
//
//    public void setSectorID(int sectorID) {
//        this.sectorID = sectorID;
//    }

    public int getSubsectorID() {
        return SubsectorID;
    }

//    public void setSubsectorID(int subsectorID) {
//        SubsectorID = subsectorID;
//    }

    public double getCurrentRatio() {
        return currentRatio;
    }

    public void setCurrentRatio(double currentRatio) {
        this.currentRatio = currentRatio;
    }
    public void printStockDetails() {
        System.out.println("Ticker Symbol : " + tickerSymbol);
        System.out.println("Ticker Name   : " + tickerName);
        System.out.println("Sector ID     : " + sectorID);
        System.out.println("Subsector ID  : " + SubsectorID);
        System.out.println("Market Cap   : " + marketCap);
        System.out.println("Current Ratio: " + currentRatio);
    }
}

