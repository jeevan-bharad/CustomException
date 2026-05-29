package org.example;

public class YoungerAgeException extends RuntimeException{

    YoungerAgeException()
    {
        super("vay nahi baba tuz ajun he as karayach");
    }
    YoungerAgeException(String msg)
    {
        super(msg);
    }

}
