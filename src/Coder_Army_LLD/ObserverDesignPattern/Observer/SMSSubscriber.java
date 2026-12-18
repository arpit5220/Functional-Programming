package Coder_Army_LLD.ObserverDesignPattern.Observer;

import Coder_Army_LLD.ObserverDesignPattern.ObservableSubject.Product;

public class SMSSubscriber implements Observer {
    private final String phone;

    public SMSSubscriber(String phone) {
        this.phone = phone;
    }

    @Override
    public void update(Product product) {
        System.out.println("SMS sent to " + phone + ": "
                + product.getName() + " is back in stock!");
    }
}
