package dungeonmania.entities;

import dungeonmania.Game;

public interface LogicEntity {
    public abstract void updateActivationCondition(Game game);

    public abstract boolean isActivated();
}
