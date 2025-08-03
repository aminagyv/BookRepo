import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Book[] books=new Book[10];
        System.out.println("What do you want to do?\n" +
                " 1. Add new book\n" +
                " 2. View all books\n" +
                " 3. View a book by id");
        int a = sc.nextInt();
        int kitabsayi=0;

        while (a > 0) {
            switch (a) {
                case 1:
                    if (kitabsayi>books.length){
                        System.out.println("yer doludur!");
                    }
                    Book book = new Book();
                    System.out.println("Book Name:");
                    book.setBookName(sc.nextLine());
                    sc.nextLine();
                    System.out.println("Book Id:");
                    book.setId(sc.nextInt());
                    books[kitabsayi]=book;
                    System.out.println("The book has been added");

                    break;


                case 2:
                    System.out.println("Books:");
                    for (int i = 0; i < ArrayBook.book.length; i++) {
                        System.out.println("Book Name: " + ArrayBook.book[i].getBookName());
                        System.out.println("Book Id: " + ArrayBook.book[i].getId());
                        break;

                    }

                case 3:
                    System.out.println("Enter id:");
                    int id=sc.nextInt();
                    for (int i=0;i<books.length;i++) {
                        if (books[i].getId() == id){
                            System.out.println("Book: "+books[i].getId()+books[i].getBookName());
                        }
                            break;
                    }

            }
            System.out.println("What do you want to do?\n"+
                    " 1. Add new book\n"+
                    " 2. View all books\n"+
                    " 3. View a book by id");
            sc.nextInt();



        }


    }
}