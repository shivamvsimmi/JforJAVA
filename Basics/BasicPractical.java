package JforJAVA.Basics;

public class BasicPractical {
    public static void main(String[] args) {
        
        // addition of two values
        int a = 10;
        int b = 20;
        int result = a + b;
        System.out.println("Addition is: "+result);

        // Subtraction 
        int aa = 70;
        int bb = 20;
        int res = aa - bb;
        System.out.println("Subtraction is: "+res);    
        
        // We can do multiply and division as well

        // Swapping two values using third variable

        int first = 25;
        int second = 35;
        int swap;
        System.out.println("Values before swapping "+first+ "," +second);

        swap = first;
        first = second;
        second = swap;
        System.out.println("Values after swapping "+first+ "," +second);

        // Swapping two numbers without using third variable

        int mono = 20;
        int di = 10;

        System.out.println("Values before swapping "+mono+ "," +di);

        mono =  mono + di;
        di = mono - di;
        mono = mono - di;

        System.out.println("Values after swapping without 3rd variable" +mono+ "," +di);        
    }
    
}
