package Coder_Army_LLD.StrategyDesignPattern.strategies.fly;

import java.sql.SQLOutput;

public class FlyWithWings implements FlyStrategy{
    @Override
    public void fly() {
        System.out.println("Flies With Wings");
    }
}
