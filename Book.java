public class Book {
    //properties
    private final int id;
    private final String title;
    private final String author;
    private boolean isAvailable;

    //constructor
    public Book(int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    //getters
    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    //setters
    public void setAvailable(boolean available){
        this.isAvailable = available;
    }

    @Override
    public String toString(){
        return id + " "+ title + " by " + author + (isAvailable ? " (Available)" : " (Not Available)");
    }

}
