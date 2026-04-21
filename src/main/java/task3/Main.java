package task3;

interface Printable {
    void print(Book book);
}

public class Main {
    public static void main(String[] args) {

        Book book = new Book("Anon", "James", 500);

        Printable anon = new Printable() {
            @Override
            public void print(Book b) {
                System.out.println("Анонімний клас: " + b.getTitle());
            }
        };

        anon.print(book);

        Printable lambda = b -> System.out.println("Лямбда: " + b.getTitle());

        lambda.print(book);
    }
}
