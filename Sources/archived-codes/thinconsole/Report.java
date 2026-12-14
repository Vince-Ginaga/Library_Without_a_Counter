
public class Report {

    public String generate(User user, Book book) {

        String status;

        if (!book.isAvailable()) {
            status = "Borrowed";
        } else if (book.isReserved()) {
            status = "Reserved";
        } else {
            status = "Available";
        }

        return "===== LIBRARY REPORT ====="
                + "\nUser ID: " + user.getUserId()
                + "\nUser Name: " + user.getName()
                + "\nBook ID: " + book.getBookId()
                + "\nBook Title: " + book.getTitle()
                + "\nBook Status: " + status;
    }
}