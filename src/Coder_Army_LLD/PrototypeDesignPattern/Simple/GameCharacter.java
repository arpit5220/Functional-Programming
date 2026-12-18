package Coder_Army_LLD.PrototypeDesignPattern.Simple;

import Coder_Army_LLD.PrototypeDesignPattern.Prototype;

public class GameCharacter implements Prototype<GameCharacter> {  // Simple means it has only primitive data types
    private String type;
    private int health;
    private int attackPower;
    private int speed;
    private int defence;

    public GameCharacter(String type, int health, int attackPower,
                         int speed, int defence) {
        this.type = type;
        this.health = health;
        this.attackPower = attackPower;
        this.speed = speed;
        this.defence = defence;
    }

    private GameCharacter(GameCharacter original) {
        this.type = original.type;
        this.health = original.health;
        this.attackPower = original.attackPower;
        this.speed = original.speed;
        this.defence = original.defence;
    }

    @Override
    public GameCharacter copy() {
        return new GameCharacter(this);
    }

    public void setHealth(int health) {
        this.health = health;
    }

    @Override
    public String toString() {
        return "GameCharacter{type='" + type + "', health=" + health
                + ", attackPower=" + attackPower + ", speed=" + speed
                + ", defence=" + defence + "}";
    }
}
