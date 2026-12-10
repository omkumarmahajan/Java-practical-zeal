
import java.util.*;

class Book {
    int id;
    String title, author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
}

public class practical10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        int choice, id;

        do {
            System.out.println("\n1.Add  2.Display  3.Search");
            System.out.println("4.Update  5.Delete  6.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, title, author));
                    System.out.println("Book Added!");
                    break;

                case 2:
                    for (Book b : books) {
                        System.out.println(b.id + " " + b.title + " " + b.author);
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    boolean found = false;

                    for (Book b : books) {
                        if (b.id == id) {
                            System.out.println(b.id + " " + b.title + " " + b.author);
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Book Not Found!");
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    found = false;

                    for (Book b : books) {
                        if (b.id == id) {
                            System.out.print("New Title: ");
                            b.title = sc.nextLine();
                            System.out.print("New Author: ");
                            b.author = sc.nextLine();
                            System.out.println("Book Updated!");
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Book Not Found!");
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    found = false;

                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).id == id) {
                            books.remove(i);
                            System.out.println("Book Deleted!");
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Book Not Found!");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
