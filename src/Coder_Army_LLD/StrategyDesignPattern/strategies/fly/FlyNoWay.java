package Coder_Army_LLD.StrategyDesignPattern.strategies.fly;

public class FlyNoWay implements FlyStrategy{
    @Override
    public void fly() {
        System.out.println("Can't Fly");
    }
}
