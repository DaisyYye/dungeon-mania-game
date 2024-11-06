package dungeonmania.entities.buildables;

import dungeonmania.battles.BattleStatistics;
import dungeonmania.entities.Player;

public class MidnightArmour extends Buildable {
    private int attack;
    private int defense;

    public MidnightArmour(int attack, int defense) {
        super(null);
        this.attack = attack;
        this.defense = defense;
    }

    public void use(Player player) {
        BattleStatistics currentStats = player.getBattleStatistics();

        BattleStatistics newStats = new BattleStatistics(currentStats.getHealth(), currentStats.getAttack() + attack,
                currentStats.getDefence() + defense, currentStats.getMagnifier(), currentStats.getReducer(),
                currentStats.isInvincible(), currentStats.isEnabled());

        player.setBattleStatistics(newStats);
    }

}
