package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory;

import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Button;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Checkbox;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.LinuxButton;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.LinuxCheckbox;

public class LinuxFactory implements GUIFactory{

    @Override
    public Button createButton() {
        return new LinuxButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LinuxCheckbox();
    }
}
