package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory;

import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Button;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Checkbox;

public interface GUIFactory {

    Button createButton();

    Checkbox createCheckbox();
}
