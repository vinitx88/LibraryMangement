package main.java.com.library.observer;

public interface Subject {
    void addObserver(Observer o);
    void notifyObservers(String message);
}
