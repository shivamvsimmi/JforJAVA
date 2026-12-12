package JforJAVA.Operators;

public class arithmatic {
    public static void main(String[] args) {
        // Arithmatic operators (+ , - , * , / , % and += , -= , *= , /= , %= and ++ , -- , ** , //)

        int a = 15;
        int b = 5;

        System.out.println("Addition is :" + (a+b));
        System.out.println("Subtraction is :" + (a-b));
        System.out.println("Multiplication is :" + (a*b));
        System.out.println("Division is :" + (a/b));
        System.out.println("Remainder is :" + (a%b));   
        
        int c = 25;
        c = c + 5; // Value of c will increased by 5.
        System.out.println("Value of c after first increment : "+c);
        c += 5; // Value of c will increased by 5 again. We can perform same operation using other operators.

        System.out.println("Value of c after second increment : "+c);
    }
    
}
