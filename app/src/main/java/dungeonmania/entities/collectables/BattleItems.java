package dungeonmania.entities.collectables;

import dungeonmania.battles.BattleStatistics;

public interface BattleItems {
    public abstract BattleStatistics applyBuff(BattleStatistics origin);

    public abstract int getDurability();
}
