class Book {
    private static int idCounter = 1;
    private int id;
    private String title;
    private String authorName;
    private String authorActiveYear;
    private String publishedYear;
    private String status;

    public Book() {
        this.id = idCounter++;
    }

    public Book(String title, String authorName, String authorActiveYear, String publishedYear, String status) {
        this();
        this.title = title;
        this.authorName = authorName;
        this.authorActiveYear = authorActiveYear;
        this.publishedYear = publishedYear;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorActiveYear() {
        return authorActiveYear;
    }

    public void setAuthorActiveYear(String authorActiveYear) {
        this.authorActiveYear = authorActiveYear;
    }

    public String getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(String publishedYear) {
        this.publishedYear = publishedYear;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return id + "\n" + authorName + " (" + authorActiveYear + ") " + "\n" + publishedYear + "\n" + status;
    }
}
