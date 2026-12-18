package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory;

import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Button;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Checkbox;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.WindowsButton;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.WindowsCheckbox;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
