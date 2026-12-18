package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac Button");
    }
}
