package Coder_Army_LLD.FactoryDesignPattern.SimpleFactory;

import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product.Button;
import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product.LinuxButton;
import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product.MacButton;
import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product.WindowsButton;

public class ButtonFactory {

    public static Button CreateButton(String os){

        if("Windows".equalsIgnoreCase(os)){
            return new WindowsButton();
        }else if("Mac".equalsIgnoreCase(os)){
            return new MacButton();
        }else if("Linux".equalsIgnoreCase(os)){
            return new LinuxButton();
        }

        throw new IllegalArgumentException("Unsupported os: " + os);
    }
}
