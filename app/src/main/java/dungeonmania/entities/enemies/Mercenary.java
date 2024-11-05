package dungeonmania.entities.enemies;

import dungeonmania.Game;
import dungeonmania.battles.BattleStatistics;
import dungeonmania.entities.Entity;
import dungeonmania.entities.Interactable;
import dungeonmania.entities.Player;
import dungeonmania.entities.PotionListener;
import dungeonmania.entities.collectables.Treasure;
import dungeonmania.entities.collectables.potions.InvincibilityPotion;
import dungeonmania.entities.collectables.potions.InvisibilityPotion;
import dungeonmania.entities.collectables.potions.Potion;
import dungeonmania.entities.enemies.MoveStrategy.HostileMoveStrategy;
import dungeonmania.entities.enemies.MoveStrategy.RandomMovementStrategy;
import dungeonmania.entities.enemies.MoveStrategy.RunAwayMoveStrategy;
import dungeonmania.entities.enemies.MoveStrategy.AlliedMovement;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Mercenary extends Enemy implements Interactable, PotionListener {
    public static final int DEFAULT_BRIBE_AMOUNT = 1;
    public static final int DEFAULT_BRIBE_RADIUS = 1;
    public static final double DEFAULT_ATTACK = 5.0;
    public static final double DEFAULT_HEALTH = 10.0;

    private int bribeAmount = Mercenary.DEFAULT_BRIBE_AMOUNT;
    private int bribeRadius = Mercenary.DEFAULT_BRIBE_RADIUS;

    private double allyAttack;
    private double allyDefence;
    private boolean allied = false;
    private boolean alliedTemporarily = false;
    private boolean isAdjacentToPlayer = false;
    private AlliedMovement alliedMovement;

    public Mercenary(Position position, double health, double attack, int bribeAmount, int bribeRadius,
            double allyAttack, double allyDefence) {
        super(position, health, attack);
        this.bribeAmount = bribeAmount;
        this.bribeRadius = bribeRadius;
        this.allyAttack = allyAttack;
        this.allyDefence = allyDefence;
        setMovementStrategy(new HostileMoveStrategy());
        this.alliedMovement = new AlliedMovement(false);
    }

    public boolean isAllied() {
        return allied || alliedTemporarily;
    }

    public boolean isPermanantlyAllied() {
        return allied;
    }

    public void setAllied(boolean allied) {
        this.allied = allied;
        updateMovementStrategy();
    }

    public void setAlliedTemporarily(boolean alliedTemporarily) {
        this.alliedTemporarily = alliedTemporarily;
        updateMovementStrategy();
    }

    public void handleSceptreEffect(boolean applyEffect) {
        setAlliedTemporarily(applyEffect);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (isAllied())
            return;
        super.onOverlap(map, entity);
    }

    /**
     * check whether the current merc can be bribed
     * @param player
     * @return
     */
    private boolean canBeBribed(Player player) {
        if (player.hasSceptre()) {
            return true;
        }
        return (bribeRadius >= 0 && player.countUsableTreasures() >= bribeAmount);
    }

    /**
     * bribe the merc
     */
    private void bribe(Player player) {
        for (int i = 0; i < bribeAmount; i++) {
            player.use(Treasure.class);
        }

    }

    @Override
    public void interact(Player player, Game game) {
        if (!canBeBribed(player)) {
            return;
        }
        if (player.hasSceptre()) {
            player.getSceptre().use(game);
            return;
        }
        allied = true;
        setMovementStrategy(alliedMovement);
        bribe(player);
        if (!isAdjacentToPlayer && Position.isAdjacent(player.getPosition(), getPosition()))
            alliedMovement.setAdjacentToPlayer(true);
    }

    @Override
    public boolean isInteractable(Player player) {
        return !isAllied() && canBeBribed(player);
    }

    @Override
    public BattleStatistics getBattleStatistics() {
        if (!isAllied())
            return super.getBattleStatistics();
        return new BattleStatistics(0, allyAttack, allyDefence, 1, 1);
    }

    @Override
    public void notifyPotion(Potion potion) {
        if (isAllied())
            return;

        if (potion instanceof InvisibilityPotion)
            setMovementStrategy(new RandomMovementStrategy());
        if (potion instanceof InvincibilityPotion)
            setMovementStrategy(new RunAwayMoveStrategy());
    }

    @Override
    public void notifyNoPotion() {
        if (isAllied())
            return;

        setMovementStrategy(new HostileMoveStrategy());
    }

    private void updateMovementStrategy() {
        if (isAllied()) {
            setMovementStrategy(alliedMovement);
        } else {
            setMovementStrategy(new HostileMoveStrategy());
        }
    }
}
