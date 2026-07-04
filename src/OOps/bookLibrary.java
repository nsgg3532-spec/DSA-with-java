package OOps;



class bookLibrary {
    public static void main(String[] args) {
    book mybook = new book("Gaban","munshi premchand");
    mybook.borrowBook();
    mybook.returnBook();
    mybook.displayInfo();
    }
}
class book{
    String title;
    String author;
    boolean isAvailable = true;
 public book(String title, String author){
     this.title = title;
     this.author = author;
 } 
 void borrowBook(){
     if(isAvailable){
         isAvailable = false;
         System.out.println("Book Borrowed succesfull");
     }else{
         isAvailable = true;
         System.out.println("Book is already Borrow");
     }
 }
 void returnBook(){
     boolean isAvailable = true;
     System.out.println("Book returned!");
 }
 void displayInfo(){
     System.out.println("Book title:"+title+"\nBook Author"+author+"\nAvailablity : "+isAvailable);
 }
}