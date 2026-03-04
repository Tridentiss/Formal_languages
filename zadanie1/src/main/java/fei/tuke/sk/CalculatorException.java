package fei.tuke.sk;

public class CalculatorException extends RuntimeException {
    // TODO: implement me

    public CalculatorException(String message){
        super(message);
    }

    public CalculatorException(String message, Throwable cause){
        super(message, cause);
    }
}
