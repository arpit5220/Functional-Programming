package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory;


import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Button;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Checkbox;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.MacButton;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.MacCheckbox;

public class MacFactory implements GUIFactory{

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
