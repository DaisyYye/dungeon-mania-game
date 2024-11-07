package dungeonmania.entities;

import dungeonmania.Game;
import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.util.Position;

public class LightBulb extends Entity implements LogicEntity {
    private boolean activated;
    private LogicCondition logicCondition;

    public LightBulb(Position position, LogicCondition logic) {
        super(position.asLayer(Entity.ITEM_LAYER));

        // is logic a string? is it a dream? whose to say
        setLogicCondition(logic);
        activated = false; // light bulbs always created off
    }

    public void setLogicCondition(LogicCondition logic) {
        this.logicCondition = logic;
    }

    @Override
    public boolean isActivated() {
        return activated;
    }

    @Override
    public void updateActivationCondition(Game game) {
        this.activated = logicCondition.hasActivatedCondition(this, game);
    }
}
