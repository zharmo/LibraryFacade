package main;

class BookSystem{
    public void issueBook(){
        System.out.println(" issue in book");
    }
    public void returnBook(){
        System.out.println(" return in book");
    }
}

class NotificationSystem{
    public void sendEmail(){
        System.out.println(" Sending in Email");
    }
    public void sendSMS(){
        System.out.println(" Sending in SMS");
    }
}

class CalculationSystem{
    public void calculateFind(){
        System.out.println(" Calculate the system ");
    }
    public void resetFine(){
        System.out.println(" Reset the system calculator");
    }
}

class SmartLibraryManagementSystem{
    private BookSystem book;
    private NotificationSystem notifacation;
    private CalculationSystem calculator;

    public SmartLibraryManagementSystem(){
        this.book = new BookSystem();
        this.calculator = new CalculationSystem();
        this.notifacation= new NotificationSystem();
    }
    public void openLibrary(){
        book.issueBook();
        calculator.calculateFind();
        notifacation.sendEmail();
    }
    public void closeLibrary(){
        book.returnBook();
        calculator.resetFine();
        notifacation.sendSMS();
    }

}
public class Main {
    public static void main(String[] args) {
        SmartLibraryManagementSystem smart= new SmartLibraryManagementSystem();
        System.out.println(" opening in library");
        smart.openLibrary();
        System.out.println("\n closing library");
        smart.closeLibrary();

    }
}