import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Entry {
    public static boolean checker(List books, String book){
        if(books.contains(book)){
            return true;
        }
        else{
            return false;
        }
    }

    public static List<String> replacer(List<String> Books, String toReplace, String toReplaceWith){
        if(Books.contains(toReplace)){
            System.out.println("-> Replacing...");
            int index = Books.indexOf(toReplace);
            Books.set(index, toReplaceWith);
            System.out.println("Book replaced!");
        }
        else{
            System.out.println("This book doesn't exist. Add it so you can replace it!");
        }
        return Books;
    }

    public static void library(List<String> Books){
        System.out.println("Current library books: vvvv ");
        int count = 1;
        for(int i = 0;i<=((Books.size()) - 1); i++){
            System.out.print(count + ") " + Books.get(i) + "\n");
            count += 1;
        }
        System.out.println("\n");
    }

    public static List<String> delete(List<String> Books, String toDelete){
        Books.remove(toDelete);
        System.out.println("--> Removed " + toDelete + " !");
        System.out.println("Deleted book named " + toDelete);
        return Books;
    }
    public static void main(String[] args) throws Exception {
        List<String> Books = new ArrayList<>();
        int loop = 0;
        while (true) { 
            if(loop == 0){
                System.out.println("Hello and welcome to Library System!\nWhat do you wanna do? (add) \n(To exit: press \"?\")");
            }
            else if(loop >= 1){
                System.out.println("--> Anything else?\nWhat do you wanna do? (add, replace, delete) \n(To exit: press \"?\")");
            }
            
            Scanner input = new Scanner(System.in);
            System.out.println("Enter your action: ");
            String decision = input.nextLine();
            if("add".equals(decision)){
                System.out.println("--> Adding a book");
                System.out.println("Enter a book name: ");
                String bookEntry = input.nextLine();
                if(checker(Books, bookEntry)){
                    System.out.println("You seem to already have a book with that name!");
                    System.out.println("Try adding a new book.");
                    continue;
                }

                else{
                    Books.add(bookEntry);
                    System.out.println("book added!");
                    
                    library(Books);

                    loop += 1;
                }

            }
            else if("replace".equals(decision)){
                // replacement function here
                System.out.println("--> Replacing a book:");
                System.out.println("Enter the book name you want to replace: ");
                String toReplace = input.nextLine();
                System.out.println("Enter the book name to replace it with: ");
                String toReplaceWIth = input.nextLine();

                replacer(Books, toReplace, toReplaceWIth);
                library(Books);
            }
            else if("delete".equals(decision)){
                // delete func here
                System.out.println("--> Deleting a book: ");
                System.out.println("Enter the book name you want to delete from your library: ");
                String toDelete = input.nextLine();

                delete(Books, toDelete);
                library(Books);
            }
            else if("?".equals(decision)){
                break;
            }
        }
    }
}
