import java.math.BigInteger;

public class ASSIGNMNET2 {

    public static void main(String[] args) {
        stocks appleStocks = new stocks("AAPL", "APPLE INC", 34, 176);
        appleStocks.setMarketCap(new BigInteger("34000000000000000"));
        appleStocks.setCurrentRatio(3.83);

        // CALL INSTANCE METHOD
        appleStocks.printStockDetails();
    }
}

