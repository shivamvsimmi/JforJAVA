package JforJAVA.Operators;

public class bitwise {
    public static void main(String[] args) {
        // Bitwise operators (& , | , ~ , ^ )

        int a = 2; // 00000000 00000000 00000000 00000010
        int b = 3; // 00000000 00000000 00000000 00000011

        System.out.println("Bitwise AND operator : " + (a & b)); // 00000000 00000000 00000000 00000010 --> 2
        System.out.println("Bitwise OR operator : " + (a | b)); // 00000000 00000000 00000000 00000011 --> 3
        System.out.println("Bitwise NOT operator : " + (~a)); // 11111111 11111111 11111111 11111101 --> -3
        System.out.println("Exclusive OR operator : " + (a ^ b)); // 00000000 00000000 00000000 00000001 --> 1

        // Shift operators (<< , >>)
        int ls = a << 1;
        int rs = a >> 1;

        System.out.println("Left shift by 1 bit : "+ ls);
        System.out.println("Right shift by 1 bit : "+ rs);

    }
}
