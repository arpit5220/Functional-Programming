package Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product;

import java.sql.SQLOutput;

public class LinuxButton implements Button{


    @Override
    public void render() {
        System.out.println("Rendering Linux Button");
    }
}
