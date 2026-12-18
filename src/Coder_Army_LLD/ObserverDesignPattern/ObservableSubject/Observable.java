package Coder_Army_LLD.ObserverDesignPattern.ObservableSubject;

import Coder_Army_LLD.ObserverDesignPattern.Observer.Observer;

public interface Observable {

    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers();
}
