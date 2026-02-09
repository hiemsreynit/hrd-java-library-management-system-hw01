import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static final Scanner input = new Scanner(System.in);

    static Book[] books;

    public static Pattern pattern;
    public static String name;
    public static String address;

    public static Table table;
    public static CellStyle centerStyle;
    public static int pageSize = 4;
    public static int currentPage = 0;
    public static int totalRecord;
    public static int totalPage;

    public static final String BLUE = "\u001B[34m";
    public static final String RED = "\u001B[31m";
    public static final String RESET = "\u001B[0m";
    public static final String PURPLE = "\u001B[35m";
    public static final String GREEN = "\u001B[32m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String PINK = "\u001B[38;5;206m";

    public static void main(String[] args) {
        books = new Book[6];
        books[0] = new Book("Phka Srapon", "Nou Hach", "1916-1975", "1949", "Available");
        books[1] = new Book("Kolab Pailin", "Nhok Them", "1903-1974", "1943", "Unavailable");
        books[2] = new Book("Mea Lea Duong Chet", "Nou Hach", "1916-1975", "1972", "Available");
        books[3] = new Book("Sophat", "Rim Kin", "1911-1959", "1942", "Available");
        books[4] = new Book("Tuk Boeng Tonle Sap", "Im Thok", "1927-1958", "1952", "Available");
        books[5] = new Book("Tuk Boeng Tonle Sap", "Im Thok", "1927-1958", "1952", "Available");

        setupLibrary();
        do {
            header();
            menuDisplay();
            System.out.print("=> Choose option (1-8) : ");
            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 -> addBook();
                case 2 -> {
                    showAllBooks();
                    System.out.println();
                    System.out.print("Press " + CYAN + "\"ENTER\"" + RESET + " to continue...");
                    input.nextLine();
                    System.out.println();
                }
                case 3 -> {
                    showAvailableBooks();
                    System.out.println();
                    System.out.print("Press " + CYAN + "\"ENTER\"" + RESET + " to continue...");
                    input.nextLine();
                    System.out.println();
                }
                case 4 -> borrowBook();
                case 5 -> returnBook();
                case 6 -> showByRowSetting();
                case 7 -> deleteById();
                case 8 -> System.exit(0);
                default -> System.out.println(RED + "The choice is not included in the system!" + RESET);
            }
        } while (true);

    }

    public static void setupLibrary() {
        String nameValidation = "^[a-zA-Z\\s]+$";
        String addressValidation = "^[a-zA-Z\\s,]+$";
        pattern = Pattern.compile(nameValidation);
        pattern = Pattern.compile(addressValidation);
        DateTimeFormatter customDateTime = DateTimeFormatter.ofPattern("EEE-MMM-dd HH:mm:ss yyyy");
        LocalDateTime date = LocalDateTime.now();
        String formatter = date.format(customDateTime);
        System.out.println("=+".repeat(20) + PINK + "< SET UP LIBRARY >" + RESET + "=+".repeat(20));
        while (true) {
            System.out.print("=> Enter Library's Name: ");
            name = input.nextLine();
            if (name.matches(nameValidation)) {
                while (true) {
                    System.out.print("=> Enter Library's Address: ");
                    address = input.nextLine();
                    if (address.matches(addressValidation)) {
                        System.out.println(BLUE + "\"" + name + "\" " + RESET + "Library is already created in " + BLUE + "\"" + address + "\" " + RESET + "address successfully on " + BLUE + formatter + RESET);
                        break;
                    } else {
                        System.out.println(RED + "Invalid Address" + RESET);
                    }
                }
                break;
            } else {
                System.out.println(RED + "Invalid Name!" + RESET);
            }
        }
    }

    public static void header() {
        System.out.println(PURPLE + "=".repeat(100) + RESET);
        System.out.println(BLUE + "\t\t\t\t\t\t\t\t" + name.toUpperCase() + " LIBRARY, " + address.toUpperCase() + " " + RESET);
        System.out.println(PURPLE + "=".repeat(100) + RESET);
    }

    public static void menuDisplay() {
        System.out.println("1. Add Book");
        System.out.println("2. Show All Books");
        System.out.println("3. Show Available Books");
        System.out.println("4. Borrow Books");
        System.out.println("5. Return Books");
        System.out.println("6. Set row to show Records");
        System.out.println("7. Delete Book by Id");
        System.out.println("8. Exit");
        System.out.println("-".repeat(50));
    }

    public static void addBook() {
        Book newBook = new Book();

        String[] validations = new String[4];
        validations[0] = "^[a-zA-Z\\s,?0-9]+$";
        validations[1] = "^[a-zA-Z\\s]+$";
        validations[2] = "\\d{4}-\\d{4}";
        validations[3] = "\\d{4}";
        for (String validation : validations) {
            pattern = Pattern.compile(validation);
        }

        System.out.println(">".repeat(20) + BLUE + "Add Book Info " + RESET + "<".repeat(20));
        System.out.println("==> Book ID : " + newBook.getId());
        while (true) {
            System.out.print("==> Enter Book's Name : ");
            String title = input.nextLine();
            if (title.matches(validations[0])) {
                newBook.setTitle(title);
                while (true) {
                    System.out.print("==> Enter Book Author Name : ");
                    String author = input.nextLine();
                    if (author.matches(validations[1])) {
                        newBook.setAuthorName(author);
                        while (true) {
                            System.out.print("==> Enter Author Year Active [1234-4321] : ");
                            String activeYear = input.nextLine();
                            String[] years = activeYear.split("-");
                            int start = Integer.parseInt(years[0]);
                            int end = Integer.parseInt(years[1]);
                            if (activeYear.matches(validations[2]) && start >= end || (end - start) < 18) {
                                System.out.println(RED + "Start year cannot be after End year or The year gap is not valid." + RESET);
                            } else {
                                newBook.setAuthorActiveYear(activeYear);
                                while (true) {
                                    System.out.print("==> Enter Published Year : ");
                                    String pubYear = input.nextLine();
                                    int published = Integer.parseInt(pubYear);
                                    if (pubYear.matches(validations[3]) && (published - start) >= 18) {
                                        newBook.setPublishedYear(pubYear);
                                        newBook.setStatus("Available");
                                        books = Arrays.copyOf(books, books.length + 1);
                                        books[books.length - 1] = newBook;
                                        System.out.println(BLUE + "Book is added successfully!" + RESET);
                                        break;
                                    } else {
                                        System.out.println(RED + "Published year is invalid!" + RESET);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                    } else {
                        System.out.println(RED + "Author's name is invalid!" + RESET);
                    }
                }
                break;
            } else {
                System.out.println(RED + "The title is invalid!" + RESET);
            }
        }
    }

    public static void showAllBooks() {
        totalRecord = books.length;
        totalPage = (int) Math.ceil((double) totalRecord / pageSize);

        outerBreak:
        while (true) {
            tableHeader();

            int start = currentPage * pageSize;
            int end = Math.min(start + pageSize, totalRecord);

            System.out.println("--- Page " + (currentPage + 1) + " of " + totalPage + " ---");
            for (int i = start; i < end; i++) {
                if (!(books[i].getStatus().equals("Deleted"))) {
                    table.addCell(CYAN + books[i].getId() + RESET, centerStyle);
                    table.addCell(GREEN + books[i].getTitle() + RESET, centerStyle);
                    table.addCell(books[i].getAuthorName() + " (" + books[i].getAuthorActiveYear() + ") ", centerStyle);
                    table.addCell(CYAN + books[i].getPublishedYear() + RESET, centerStyle);
                    if (books[i].getStatus().equalsIgnoreCase("unavailable")) {
                        table.addCell(RED + books[i].getStatus() + RESET, centerStyle);
                    } else {
                        table.addCell(GREEN + books[i].getStatus() + RESET, centerStyle);
                    }
                }
            }
            System.out.println(table.render());
            System.out.println("1. First\t\t\t2. Next\t\t\t3. Previous\t\t\t4. Last\t\t\t5. Exit");
            System.out.println();
            System.out.print("==> Enter your choice (1-5) : ");
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    currentPage = 0;
                }
                case 2 -> {
                    if (currentPage < totalPage - 1) currentPage++;
                }
                case 3 -> {
                    if (currentPage > 0) currentPage--;
                }
                case 4 -> {
                    currentPage = totalPage - 1;
                }
                case 5 -> {
                    break outerBreak;
                }
                default -> System.out.println(RED + "Invalid Choice!" + RESET);
            }
        }
    }

    public static void showAvailableBooks() {
        tableHeader();

        for (Book book : books) {
            if (!(book.getStatus().equals("Unavailable") || book.getStatus().equals("Deleted"))) {
                table.addCell(CYAN + book.getId() + RESET, centerStyle);
                table.addCell(GREEN + book.getTitle() + RESET, centerStyle);
                table.addCell(book.getAuthorName() + " (" + book.getAuthorActiveYear() + ") ", centerStyle);
                table.addCell(CYAN + book.getPublishedYear() + RESET, centerStyle);
                table.addCell(GREEN + book.getStatus() + RESET, centerStyle);
            }
        }
        System.out.println(table.render());
    }

    public static void showAllBooksToDelete() {
        table = new Table(5, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
        centerStyle = new CellStyle(CellStyle.HorizontalAlign.center);

        table.setColumnWidth(0, 5, 10);
        table.setColumnWidth(1, 30, 50);
        table.setColumnWidth(2, 40, 50);
        table.setColumnWidth(3, 20, 30);
        table.setColumnWidth(4, 20, 25);

        table.addCell(BLUE + "ID" + RESET, centerStyle);
        table.addCell(BLUE + "TITLE" + RESET, centerStyle);
        table.addCell(BLUE + "AUTHOR" + RESET, centerStyle);
        table.addCell(BLUE + "PUBLISHED DATE" + RESET, centerStyle);
        table.addCell(BLUE + "STATUS" + RESET, centerStyle);

        for (Book book : books) {
            if (!(book.getStatus().equals("Deleted"))) {
                table.addCell(CYAN + book.getId() + RESET, centerStyle);
                table.addCell(GREEN + book.getTitle() + RESET, centerStyle);
                table.addCell(book.getAuthorName() + " (" + book.getAuthorActiveYear() + ") ", centerStyle);
                table.addCell(CYAN + book.getPublishedYear() + RESET, centerStyle);
                if (book.getStatus().equalsIgnoreCase("unavailable")) {
                    table.addCell(RED + book.getStatus() + RESET, centerStyle);
                } else {
                    table.addCell(GREEN + book.getStatus() + RESET, centerStyle);
                }
            }
        }
        System.out.println(table.render());
    }

    public static void deleteById() {
        showAllBooksToDelete();
        System.out.print("1. Enter Book Id for " + RED + "Delete" + RESET);
        System.out.println("\t\t\t\t2. Exit");
        System.out.println();

        loopBreak:
        do {
            System.out.print("==> Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    String confirm = "";
                    do {
                        boolean found = false;
                        System.out.print("==> Book Id: ");
                        int id = input.nextInt();
                        input.nextLine();

                        for (int i = 0; i < books.length; i++) {
                            if (books[i] != null && books[i].getId() == id) {
                                found = true;
                                if (!(books[i].getStatus().equalsIgnoreCase("Available"))) {
                                    System.out.println(YELLOW + "You can't delete this book, Because it has been borrowing." + RESET);
                                    continue;
                                }
                                System.out.print(YELLOW + "Are you sure want to delete this book? (Y/N) : " + RESET);
                                confirm = input.nextLine().toUpperCase();
                                if (confirm.equalsIgnoreCase("Y")) {
                                    Book[] newBook = new Book[books.length - 1];
                                    for (int oldI = 0, j = 0; oldI < books.length; oldI++) {
                                        if (oldI != i) {
                                            newBook[j++] = books[oldI];
                                        }
                                    }
                                    books = newBook;
                                    System.out.println(GREEN + "Book ID (" + id + ") deleted successfully!" + RESET);
                                    break loopBreak;
                                } else {
                                    break loopBreak;
                                }
                            }
                        }
                        if (!found) {
                            System.out.println(RED + "Book ID (" + id + ") does not exist!" + RESET);
                        }
                    } while (confirm.equalsIgnoreCase("N"));
                }
                case 2 -> {
                    break loopBreak;
                }
                default -> System.out.println(RED + "Invalid Choice!" + RESET);
            }
        } while (true);
    }

    public static void borrowBook() {
        String answer;
        System.out.println(">".repeat(20) + PURPLE + " BORROW BOOK INFO " + RESET + "<".repeat(20));
        do {
            boolean found = false;
            System.out.print("==> Enter Book Id to borrow: ");
            int id = input.nextInt();
            input.nextLine();
            for (Book book : books) {
                if (book.getId() == id) {
                    found = true;
                    if (book.getStatus().equals("Available")) {
                        book.setStatus("Unavailable");
                        System.out.println("Book ID : " + id);
                        System.out.println("Book Title : " + book.getTitle());
                        System.out.println("Book Author : " + book.getAuthorName());
                        System.out.println("Published Year : " + book.getPublishedYear() + GREEN + " is borrowed successfully!" + RESET);
                        break;
                    } else {
                        System.out.println(RED + "The book with id (" + id + ") is not available!" + RESET);
                    }
                    break;
                }
            }
            if (!found) {
                System.out.println(RED + "The book with id (" + id + ") does not exist." + RESET);
            }
            System.out.print("==> Do you want to continue? (Y/N) : ");
            answer = input.nextLine().toUpperCase();
        } while (answer.equals("Y"));
    }

    public static void returnBook() {
        String confirm;
        System.out.println(">".repeat(20) + PURPLE + " BORROW BOOK INFO " + RESET + "<".repeat(20));
        do {
            boolean found = false;
            System.out.print("==> Enter Book Id to Return: ");
            int id = input.nextInt();
            input.nextLine();

            for (Book book : books) {
                if (book.getId() == id) {
                    found = true;
                    if (book.getStatus().equalsIgnoreCase("unavailable")) {
                        book.setStatus("Available");
                        System.out.println("Book ID : " + id);
                        System.out.println("Book Title : " + book.getTitle());
                        System.out.println("Book Author : " + book.getAuthorName());
                        System.out.println("Published Year : " + book.getPublishedYear() + GREEN + " is returned successfully!" + RESET);
                        break;
                    } else {
                        System.out.println(RED + "Book ID : " + id + " failed to return..." + RESET);
                    }
                    break;
                }
            }
            if (!found) {
                System.out.println(RED + "The book with id (" + id + ") does not exist." + RESET);
            }
            System.out.print("==> Do you want to continue? (Y/N) : ");
            confirm = input.nextLine().toUpperCase();
        } while (confirm.equals("Y"));
    }

    public static void showByRowSetting() {
        String confirm = "";

        do {
            System.out.print("==> Enter number of Row to show record : ");
            int rowNumber = input.nextInt();
            input.nextLine();
            if (confirm.equalsIgnoreCase("y") && rowNumber > 0) {
                pageSize = rowNumber;
                currentPage = 0;
                System.out.println(">".repeat(20) + GREEN + " Row was set successfully! " + RESET + "<".repeat(20));
                break;
            } else {
                System.out.println(RED + "Row must be positive!" + RESET);
            }
            System.out.print("Do you want to continue? (Y/N) : ");
            confirm = input.nextLine().toUpperCase();
        } while (confirm.equalsIgnoreCase("y"));
    }

    public static void tableHeader() {
        table = new Table(
                5, BorderStyle.UNICODE_BOX_DOUBLE_BORDER
        );
        centerStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        table.setColumnWidth(0, 5, 10);
        table.setColumnWidth(1, 30, 50);
        table.setColumnWidth(2, 30, 50);
        table.setColumnWidth(3, 17, 20);
        table.setColumnWidth(4, 20, 20);

        table.addCell(BLUE + "ID" + RESET, centerStyle);
        table.addCell(BLUE + "TITLE" + RESET, centerStyle);
        table.addCell(BLUE + "AUTHOR" + RESET, centerStyle);
        table.addCell(BLUE + "PUBLISHED DATE" + RESET, centerStyle);
        table.addCell(BLUE + "STATUS" + RESET, centerStyle);
    }
}


