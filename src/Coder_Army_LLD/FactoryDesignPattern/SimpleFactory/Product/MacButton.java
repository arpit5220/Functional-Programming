package Coder_Army_LLD.FactoryDesignPattern.SimpleFactory.Product;

public class MacButton implements Button{
    @Override
    public void render() {
        System.out.println("Rendering Mac Button");
    }
}
