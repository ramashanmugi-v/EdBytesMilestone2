class BookApp {
    public static void main(String[] args) {

        System.out.println("Book practice. Every book, author and number here is invented.");

        Book[] books = {
            new Book("The Quiet Harbour", "A. Sample", 240),
            new Book("Practice Patterns", "B. Example", 412),
            new Book("Notes From Sample Town", "C. Writer", 318)
        };

        int totalPages = 0;
        int count = 0;

        for (Book book : books) {
            System.out.println(book.summary());

            totalPages += book.getPages();

            if (book.getPages() > 300) {
                count++;
            }
        }

        System.out.println();
        System.out.println("Total number of pages: " + totalPages);
        System.out.println("Books with more than 300 pages: " + count);
    }
}