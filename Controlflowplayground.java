import java.math.BigDecimal;
public class Controlflowplayground {
    public static void main(String[] args) {
        boolean someBoolean = true;
        int i = 38; // = refers to assignment of a value of a variable
        int j= 38;
        if(i==j){
            System.out.println(i+" is the same as "+j);
        }
        BigDecimal bd1 = new BigDecimal("35.15");
        BigDecimal bd2 = new BigDecimal("35.15");
        if(bd1==bd2) {// Boolean expression comparing objext bd1:"35.15" bd2:"35.15"
            System.out.println("both bid decimals are same ");
        }else{
            System.out.println("both bid decimals are not same ");
        }
        if (bd1.equals(bd2)) {//********** equals method to compare objects *********
            System.out.println("both bid decimals are same ");
        }else{
            System.out.println("both bid decimals are not same ");
        }

        boolean k = (i == 38);// == represents evaluating expression of equality
        System.out.println("value of the boolean k" + k);

        // branchcode
        if (i == 38) {// expression in the if-clause should resolve to the boolean value
            //code that executes when i is equal to 38
            System.out.println("I is 38");
        } else {
            // code that executes when i is not 38
            System.out.println("I is not 38");
        }
        // | or ||
        if (i == 38 || k && i > 26) {
            System.out.println("I is either 38 or ki true and i is greater than 26");
        } else {
            System.out.println("I is not 38");
        }
        String str1= "Aditya Sir";
        if(str1!= null &&!str1.isBlank()){
            // if(str1.isBlanck(){ //Results in a NullPointerException
            System.out.println("The string is "+str1.length());
        }else {
            System.out.println("The string is neither null or blanck");
        }

        // Ternary operator ---- EXAMPLE___
        double randomdouble = Math.random();
        String Somestring = null;
        if (randomdouble>0.5){
            Somestring = "Greater than 0.5";

        }else {
            Somestring = "less than 0.5";
        }
        System.out.println("random double value is "+randomdouble+"   somestring is "+Somestring);

        // using Ternary operator , assigning a value to someotherstring based on what the boolean expression to.
       String Someotherstring =(randomdouble>0.5)?"greater than 0.5":"less than 0.5";
        System.out.println("using Ternary operator random double value is "+randomdouble+"   somestring is "+Someotherstring);

        // ++++++ WHILE LOOP

        int x=8;
        while(x>8);
        {// while looop runs as long as the boolean expression keeps evaluating to true
            System.out.println("x is " + x);
            x--; // value of x is decremented
            System.out.println("x is " + x);
            x++; // value of x is incremented
            System.out.println("x is " + x);
        }

        stocks appleStock =new stocks("AAPL","APPLE INC", 35,167);
//        stocks msftstock =new stocks("MSFT","Microsoft INC", 34,157);
//        stocks googlestock =new stocks("GOOG","Google INC", 33,177);
        stocks anotherapplestock=new stocks("AAPL","APPLE INC", 35,167);
        if (appleStock==anotherapplestock){
            System.out.println("apple stocks are the same");
        }else {
            System.out.println("apple stocks are not the same");
        }
        dumbinvestmentadvise(appleStock);
    }

    private static void dumbinvestmentadvise(stocks stocks ) {
        // Branching Code
        if (stocks.getTickerSymbol().equalsIgnoreCase("AAPL")) {
            System.out.println("SELL!!!!!!");
        }else if (stocks.getTickerSymbol().equalsIgnoreCase("MSFT")) {
            System.out.println("hold !!!!!!");
        }else if (stocks.getTickerSymbol().equalsIgnoreCase("GOOG")) {
            System.out.println("Buy   !!!!!!");
        }else {
            System.out.println("Sell ur properties to pay Debt   !!!!!!");
        }
        //$$$$$$$$$$$$$$$$$     SWITCH STATEMENT  ##################
            switch (stocks.getTickerSymbol()) {
            case "AAPL"->  System.out.println("SELL!!!!!!");
            case "MSFT"-> System.out.println("hold !!!!!!");
            case "GOOG"-> System.out.println("Buy   !!!!!!");
            default ->  System.out.println("Sell ur properties to pay Debt from switch statment  !!!!!!");
        }
    }
}