import java.util.Scanner;

class Book {
    String name, author;
    double price;
    int num_pages;

    // Constructor
    Book(String name, String author, double price, int num_pages) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.num_pages = num_pages;
    }

    // Set methods
    void setPrice(double price) {
        this.price = price;
    }

    // Get methods
    double getPrice() {
        return price;
    }

    // toString method
    public String toString() {
        return "Book Name: " + name +
               "\nAuthor: " + author +
               "\nPrice: " + price +
               "\nPages: " + num_pages;
    }
}

class BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();

        Book[] b = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Book " + (i + 1));
            System.out.print("Name: ");
            String name = sc.next();
            System.out.print("Author: ");
            String author = sc.next();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            System.out.print("Pages: ");
            int pages = sc.nextInt();

            b[i] = new Book(name, author, price, pages);
        }

        System.out.println("\nBook Details:");
        for (int i = 0; i < n; i++) {
            System.out.println("\n" + b[i]);
        }
    }
}
