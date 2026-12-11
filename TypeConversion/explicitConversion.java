package JforJAVA.TypeConversion;

public class explicitConversion {
    public static void main(String[] args) {
        //Explicit conversion
        
        int i = 30;
        byte b;
        b = (byte) i;
        System.out.println("integer(32 bit) to Byte(8 bit): "+b);

        // If the value is more than the range of bit, answer will different. 
        int n = 300;
        byte bt;
        bt = (byte) n; // Answer will be 44 instead of 300 because, byte can store upto 8 bit (-128 to 127) only.
        System.out.println("integer(32 bit) to Byte(8 bit): "+bt);               

        int j = 107;
        char c;
        c = (char) j;
        System.out.println("integer(32 bit) to Char(16 bit): "+c);

        //Truncating Conversion 
        // If we convert any float to int, values after . will truncate.

        float f = 108.558f;
        int t;
        t = (int) f;

        System.out.println("Float value will truncated from "+f+ " to " + t);
    }
    
}
