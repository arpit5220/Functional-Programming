package Coder_Army_LLD.StrategyDesignPattern;

import Coder_Army_LLD.StrategyDesignPattern.strategies.attacks.AttackStrategy;
import Coder_Army_LLD.StrategyDesignPattern.strategies.fly.FlyStrategy;
import Coder_Army_LLD.StrategyDesignPattern.strategies.type.CharacterTypeStrategy;

public class Player {

    private final String name;

    private AttackStrategy attackStrategy;
    private FlyStrategy flyStrategy;
    private CharacterTypeStrategy characterTypeStrategy;

    public Player(String name,AttackStrategy attackStrategy, FlyStrategy flyStrategy, CharacterTypeStrategy characterTypeStrategy){
        this.name = name;
        this.attackStrategy = attackStrategy;
        this.characterTypeStrategy = characterTypeStrategy;
        this.flyStrategy = flyStrategy;
    }

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    public void setFlyStrategy(FlyStrategy flyStrategy) {
        this.flyStrategy = flyStrategy;
    }

    public void setCharacterTypeStrategy(CharacterTypeStrategy characterTypeStrategy) {
        this.characterTypeStrategy = characterTypeStrategy;
    }

    public void showStatus() {
        System.out.println("Player: " + name + " | Type: " + characterTypeStrategy.getTypeName());
    }

    public void attack() {
        System.out.print(name + " attacks: ");
        attackStrategy.attack();
    }

    public void fly() {
        System.out.print(name + " attempts to fly: ");
        flyStrategy.fly();
    }
}
