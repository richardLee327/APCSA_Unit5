package Unit5;

public class Library {
    public static void main(String[] args) {
        //Book b = new Book(); //title=null; author=null; year=0

        //Default values for all types:
        //boolean -> false
        //int -> 0
        //double ,> 0.0
        //any reference -> null

        Book b = new Book("Special Relativity", "Alber Einstein", 1920);
        System.out.println(b.getTitle());
        System.out.println(b.getAuthor());
        System.out.println(b.getYear());

        b.setYear(2222222);

        System.out.println(b.getTitle());
        System.out.println(b.getAuthor());
        System.out.println(b.getYear());
    }
}
