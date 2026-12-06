public class SimpleBookTester{
    public static void main(String[] args) {
        SimpleBook book1 = new SimpleBook(
            "One Piece", "Eiichiro Oda", 1997
        );

        SimpleBook book2 = new SimpleBook(
            "Bleach", "Tite Kubo", 2001
        );

        System.out.println("--- Initial state ---");
        System.out.println(book1);
        System.out.println(book2);

        System.out.println("\n--- Valid state Changes ---");
        System.out.println("book1 previous state: " + book1.setState("on-loan"));
        System.out.println("book2 previous state: " + book2.setState("not loanable"));

        System.out.println("--- After the changes ---");
        System.out.println(book1);
        System.out.println(book2);

        System.out.println("\n--- Invalid state change ---");
        System.out.println("Result: " + book1.setState("lost"));
        System.out.println(book1);

        System.out.println("\n--- Consecutive changes ---");

        System.out.println("Previous state: " +
                           book1.setState("unknown"));

        System.out.println("Previous state: " +
                           book1.setState("available"));

        System.out.println(book1);
    }
}
