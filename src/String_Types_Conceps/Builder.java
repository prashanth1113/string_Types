package String_Types_Conceps;

public class Builder {

    public static void main(String[] args) {

        StringBuilder s = new StringBuilder("Hello");
        s.append("World");
        System.out.println("The String is:"+s);
        s.insert(5,"Java");
        System.out.println("The New String is:"+s);

        s.reverse();

        System.out.println("The reversed String is:"+s);
    }
}
