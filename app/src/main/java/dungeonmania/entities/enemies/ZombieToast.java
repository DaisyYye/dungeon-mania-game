package dungeonmania.entities.enemies;

import java.util.Random;

import dungeonmania.entities.PotionListener;
import dungeonmania.entities.collectables.potions.InvincibilityPotion;
import dungeonmania.entities.collectables.potions.Potion;
import dungeonmania.entities.enemies.MoveStrategy.RandomMovementStrategy;
import dungeonmania.entities.enemies.MoveStrategy.RunAwayMoveStrategy;
import dungeonmania.util.Position;

public class ZombieToast extends Enemy implements PotionListener {
    public static final double DEFAULT_HEALTH = 5.0;
    public static final double DEFAULT_ATTACK = 6.0;
    private Random randGen = new Random();

    public ZombieToast(Position position, double health, double attack) {
        super(position, health, attack);
        setMovementStrategy(new RandomMovementStrategy());
    }

    @Override
    public void notifyPotion(Potion potion) {
        if (potion instanceof InvincibilityPotion)
            setMovementStrategy(new RunAwayMoveStrategy());
    }

    @Override
    public void notifyNoPotion() {
        setMovementStrategy(new RandomMovementStrategy());
    }

}
