public class Tester {
    public static void main(String[] args) {
        Book book = new Book();
        book.setTitle("king of java");
        book.setAuthor("AhmadAr");
        book.setPrice(123.45);
        book.setPages(467);
        System.out.println(book.getTitle());
        System.out.println(book.getAuthor());
        System.out.println(book.getPrice());
        System.out.println(book.getPages());

    }

}
