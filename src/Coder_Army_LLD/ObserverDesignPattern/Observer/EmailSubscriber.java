package Coder_Army_LLD.ObserverDesignPattern.Observer;

import Coder_Army_LLD.ObserverDesignPattern.ObservableSubject.Product;

public class EmailSubscriber implements Observer {
    private final String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(Product product) {
        System.out.println("Email sent to " + email + ": "
                + product.getName() + " is back in stock!");
    }
}
