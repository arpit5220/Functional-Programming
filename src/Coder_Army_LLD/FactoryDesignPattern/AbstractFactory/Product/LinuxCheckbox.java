package Coder_Army_LLD.FactoryDesignPattern.AbstractFactory.Product;

public class LinuxCheckbox implements Checkbox {

    @Override
    public void render() {
        System.out.println("Rendering Linux Checkbox");
    }
}
