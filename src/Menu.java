import java.util.Scanner;

public class Menu  {

    public void bookMenu() {
        Scanner sc=new Scanner(System.in);
        System.out.println("What do you want to do?\n"+
                " 1. Add new book\n"+
                " 2. View all books\n"+
                " 3. View a book by id");
        int a=sc.nextInt();
    }
}
