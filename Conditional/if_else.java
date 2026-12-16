package JforJAVA.Conditional;

public class if_else {
    public static void main(String[] args) {
        // Normal if-else

        int i = 6;
        if (i>5){
            System.out.println("If part will run");
        }
        else{
            System.out.println("Else part will run");
        }

        // Nested if

        int age = 15;

        if (age >= 18){
            if(age < 150){
                System.out.println("You are a valid voter");
            }else{
                System.out.println("Invalid voter");
            }
        }else{
            System.out.println("Invalid input");
        }

        // Ladder if

        int value = 2;
        if (value == 1){
            System.out.println("Value is 1");
        }
        else if (value == 2){
            System.out.println("Value is 2");
        }
        else if (value == 3){
            System.out.println("Value is 3");
        }
        else{
            System.out.println("Value not defined.");
        }        
    }
    
}
