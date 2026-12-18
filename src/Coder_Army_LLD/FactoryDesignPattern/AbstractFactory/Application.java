package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory;

import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory.GUIFactory;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Button;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product.Checkbox;

public class Application {

    private final Button button;
    private final Checkbox checkbox;

    public Application(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        checkbox.render();
    }
}
