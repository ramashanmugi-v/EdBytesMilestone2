class Book {
    private String title;
    private String author;
    private int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    String getTitle() {
        return title;
    }

    String getAuthor() {
        return author;
    }

    int getPages() {
        return pages;
    }

    String summary() {
        return title + " by " + author + " (" + pages + " pages)";
    }
}
