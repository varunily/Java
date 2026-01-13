public class Array {
    public static void main(String[] args) {
        int[] numArray = new int[]{1,2,3,4,5};
        // initialize ab INT array size of 10
        int[] Array2 = new int[10];
        System.out.println("Size of Array: "+Array2.length);
        System.out.println("value at position 3 of the Array: "+numArray[2]);// Array indexes are inclusive,they go from 0 to length-1
        
        for(int index = 0; index < numArray.length; index++){
            System.out.println("value at indel " +index+ "of numArray "+numArray[index]);
            Array2[index] = numArray[index]*numArray[index];//  this code is gets repeated as many times the loop runs

        for(int i =numArray.length-1;i>=0;i--){
            System.out.println("value at indel " +i+ "of numArray "+numArray[i]);

          // for each loop
          for(int eachelement : Array2){
              System.out.println("value in Array2 "+ eachelement );

          }
          String[] tickerarray = new String[]{"AAPL","GOOG","MSFT"};
          for(String ticker : tickerarray){
              System.out.println("Tikcersymbol "+ ticker );
          }
          int[] tickerarray2 = new int[]{15,26,37,48,59};

        }
        }

    }

}
