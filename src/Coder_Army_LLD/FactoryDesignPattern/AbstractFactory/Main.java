package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory;

import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory.GUIFactory;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory.LinuxFactory;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory.MacFactory;
import Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Factory.WindowsFactory;

public class Main {

    public static void main(String[] args) {

        String os = "Mac";

        GUIFactory factory;

        if ("Windows".equalsIgnoreCase(os)) {
            factory = new WindowsFactory();
        }
        else if ("Mac".equalsIgnoreCase(os)) {
            factory = new MacFactory();
        }
        else if ("Linux".equalsIgnoreCase(os)) {
            factory = new LinuxFactory();
        }
        else {
            throw new IllegalArgumentException("Unsupported OS: " + os);
        }

        Application application = new Application(factory);
        application.renderUI();
    }
}
