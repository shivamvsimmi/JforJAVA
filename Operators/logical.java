package JforJAVA.Operators;

public class logical {
    public static void main(String[] args) {
        // Logical && , ||

        int a = 26;
        int b = 62;
        int c = 16;

        boolean bool = (a<b) && (b>c);
        boolean newbool = (a>b) || (b<c);

        System.out.println(bool +" , "+ newbool);

    }
    
}
