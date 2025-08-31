package ru.netology.nosql.error;

public class ErrorDelete extends RuntimeException {
    public ErrorDelete(String message) {
        super(message);
    }
}
