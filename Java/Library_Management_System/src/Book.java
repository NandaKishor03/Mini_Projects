public class Book{
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int bookId, String title, String author){
        this.id = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public int getId(){ return id; }
    public String getTitle(){ return title; }
    public String getAuthor(){ return author; }
    public boolean getIsIssued(){ return isIssued; }

    public void setTitle(String title){ this.title = title; }
    public void setAuthor(String author){ this.author = author; }
    public void setIsIssued(boolean isIssued){ this.isIssued = isIssued; }

    public String toString(){
        return "Book Id: " + id + " | Title: " + title + " | Author: " + author + (isIssued? " | Book is Issued" : " | Book is Avialable");
    }
}