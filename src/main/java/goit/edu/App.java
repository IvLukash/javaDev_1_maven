package goit.edu;

public class App {
    public static void main( String[] args ) {
        User user = new User("Ivan", "Lukash");
        System.out.println(Utils.convertToJson(user));
    }
}
