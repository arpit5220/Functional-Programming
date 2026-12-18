package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product;


public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Windows Button");
    }
}
