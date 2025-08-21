package ExceptionHandling16July.AppoinmentDate;

public class InvalidDateFormatException extends  Exception {
    InvalidDateFormatException(String msg) {
        super(msg);
    }
}
