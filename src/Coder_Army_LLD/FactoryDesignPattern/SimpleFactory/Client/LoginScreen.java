package Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Client;

import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.ButtonFactory;
import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product.Button;

public class LoginScreen {

    public void render(String os) {
        Button button = ButtonFactory.CreateButton(os);
        button.render();
    }

}
