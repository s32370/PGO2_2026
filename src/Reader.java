//add tests to main

public class Reader {

    private String firstName;
    private String lastName;
    private int cardNumber; // or string check in text
    private int borrowedNumber;

    public Reader(String firstName, String lastName, int cardNumber, int borrowedNumber){
        this.borrowedNumber = borrowedNumber;
        this.cardNumber = cardNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }
// printData(), increaseBorrowedCount(), decreaseBorrowedCount()

    public void printData(){
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(cardNumber);
        System.out.println(borrowedNumber);
    }

    public void increaseBorrowedCount(){
        borrowedNumber = (borrowedNumber + 1);
    }

    public void decreaseBorrowedCount(){
        borrowedNumber = (borrowedNumber - 1);
    }
}
