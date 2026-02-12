class Book {
    int bookId;
    String title;
    
    Book(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
    }
    
    void display() {
        System.out.println(bookId + " " + title);
    }
    
    public static void main(String[] args) {
        Book book1 = new Book(101, "Java Programming");
        Book book2 = new Book(102, "Database Systems");
        
        book1.display();
        book2.display();
    }
}