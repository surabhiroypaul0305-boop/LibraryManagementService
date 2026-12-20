package exception;
public class BookNotFoundException  extends  RuntimeException{
    private String errorMsg;
    public BookNotFoundException(String errorMsg) {
        super(errorMsg);
        this.errorMsg = errorMsg;
    }
}
