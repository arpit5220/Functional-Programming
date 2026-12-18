package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product;

public class LinuxButton implements Button {


    @Override
    public void render() {
        System.out.println("Rendering Linux Button");
    }
}
