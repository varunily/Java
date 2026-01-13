public class Stringplayground {
    public static void main(String[] args) {
        String s1="Eureka";// String literal definition and strings go into literal pool
        String s2=new String("EurekaTech"); // using the new keywords
        String s3="Eureka";
        String s4=new String("Eureka");

        String concat=s1+s2;
        String anotherConcat=s1.concat(s2);
        System.out.println(concat);
        System.out.println(anotherConcat);

        System.out.println("lenngth of the String s4 is " + s3.length());
        System .out.println("upper case of another concat string is :" +anotherConcat.toUpperCase());
        System.out.println("value of anotherconcat string is :" +anotherConcat);// this string is immutability
        System.out.println(" character at position 3 of" +anotherConcat+ "=" +anotherConcat.charAt(2));// index is always count from 0 is inclusive index

        // ---------------------SUB-STRINGS---------------------//
        System.out.println("substring variation is 1 for "+anotherConcat+" is "+anotherConcat.substring(2));// inclusive beginIndex
        System.out.println("substring variation is 2 for "+anotherConcat+" is "+anotherConcat.substring(2,6));

        System.out.println("does the string " +anotherConcat+ " is "+anotherConcat.contains("eka"));
        System.out.println("position of the string eka in "+anotherConcat+" is "+anotherConcat.indexOf("eka"));
        System.out.println("comparing the 2 string "+anotherConcat+" is "+anotherConcat.compareTo(concat));
        System.out.println("does the string" +anotherConcat+ " stars with Eur:-  "+anotherConcat.startsWith("Eur"));

//  string split, where commma(.) is the delimiter
        String tickersymbol="AAPL,GOOG,MSFT";
        String[] tickerarray = tickersymbol.split("\\|");
        for(String eachticker:tickerarray){
            System.out.println("tickersymbol== " +eachticker);
        }

    }

}
