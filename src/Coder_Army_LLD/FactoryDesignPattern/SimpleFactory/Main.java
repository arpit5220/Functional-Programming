package Coder_Army_LLD.FactoryDesignPattern.SimpleFactory;

import Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Client.LoginScreen;

public class Main {

    public static void main(String[] args) {

        String os = "Windows";
        LoginScreen loginScreen = new LoginScreen();
        loginScreen.render(os);
    }




}
