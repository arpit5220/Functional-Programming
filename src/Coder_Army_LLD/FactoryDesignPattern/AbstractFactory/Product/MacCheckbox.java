package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product;

public class MacCheckbox implements Checkbox{

    @Override
    public void render() {
        System.out.println("Rendering Mac Checkbox");
    }
}
