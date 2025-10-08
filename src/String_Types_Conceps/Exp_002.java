package String_Types_Conceps;

public class Exp_002 {
    public static void main(String[] args) {
        StringBuilder S = new StringBuilder("HELLO");
       S.reverse();
       String reversed = S.toString();
        if(reversed.equals(S)){
            System.out.println("The String is palindrome");
        }else {
            System.out.println("The String is not Palindrome");
        }
    }
}
