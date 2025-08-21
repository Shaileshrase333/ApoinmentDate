package ExceptionHandling16July.AppoinmentDate;

public class PastDateException extends Exception {
    PastDateException(String msg) {
        super(msg);
    }
}
