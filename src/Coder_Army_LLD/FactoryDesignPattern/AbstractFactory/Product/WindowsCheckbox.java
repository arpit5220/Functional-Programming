package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product;

public class WindowsCheckbox implements Checkbox{
    @Override
    public void render() {
        System.out.println("Rendering Windows Checkbox");
    }
}
