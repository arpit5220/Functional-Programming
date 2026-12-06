package Coder_Army_LLD.StrategyDesignPattern.strategies;

import Coder_Army_LLD.StrategyDesignPattern.Player;
import Coder_Army_LLD.StrategyDesignPattern.strategies.attacks.BowAttack;
import Coder_Army_LLD.StrategyDesignPattern.strategies.attacks.MagicAttack;
import Coder_Army_LLD.StrategyDesignPattern.strategies.attacks.SwordAttack;
import Coder_Army_LLD.StrategyDesignPattern.strategies.fly.FlyNoWay;
import Coder_Army_LLD.StrategyDesignPattern.strategies.fly.FlyWithJet;
import Coder_Army_LLD.StrategyDesignPattern.strategies.fly.FlyWithWings;
import Coder_Army_LLD.StrategyDesignPattern.strategies.type.AssassinType;
import Coder_Army_LLD.StrategyDesignPattern.strategies.type.KnightType;
import Coder_Army_LLD.StrategyDesignPattern.strategies.type.WarriorType;

public class Main {

    public static void main(String [] args) {

        Player alex = new Player("Alex", new SwordAttack(), new FlyNoWay(), new WarriorType());

        System.out.println("--- Level 1: Starting character ---");
        alex.showStatus();
        alex.attack();
        alex.fly();

        // Same player, new weapon and a jetpack.
        System.out.println("\n--- Level 2: Equipment upgrade ---");
        alex.setAttackStrategy(new BowAttack());
        alex.setFlyStrategy(new FlyWithJet());

        alex.showStatus();
        alex.attack();
        alex.fly();

        // Same player, new character mode and wings.
        System.out.println("\n--- Level 3: Change combat type ---");
        alex.setCharacterTypeStrategy(new AssassinType());
        alex.setFlyStrategy(new FlyWithWings());

        alex.showStatus();
        alex.attack();
        alex.fly();

        // Demonstrate the last type and attack strategy.
        System.out.println("\n--- Level 4: Knight mode ---");
        alex.setCharacterTypeStrategy(new KnightType());
        alex.setAttackStrategy(new MagicAttack());
        alex.setFlyStrategy(new FlyNoWay());

        alex.showStatus();
        alex.attack();
        alex.fly();

    }

}
