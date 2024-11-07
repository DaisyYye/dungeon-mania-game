package dungeonmania.entities;

import dungeonmania.Game;
import dungeonmania.entities.enemies.Spider;
import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class SwitchDoor extends Entity implements LogicEntity, OverlappableEntity {
    //Switch doors are always created as a logical entity, and can be opened when their logical condition is satisfied.
    // They cannot be opened with a key. The door should only remain open as long as its condition for opening is still true.
    private boolean activated; //using activated as open boolean we dont need it but 
                               // maybe for consistancy we can add it if we want
    private LogicCondition logicCondition;

    public SwitchDoor(Position position, LogicCondition logic) {
        super(position.asLayer(Entity.DOOR_LAYER));
        setLogicCondition(logic);
        activated = false;
    }

    public void setLogicCondition(LogicCondition logic) {
        this.logicCondition = logic;
    }

    //like regular doors but not
    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        if (activated || entity instanceof Spider) {
            return true;
        }
        return (entity instanceof Player && activated);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (!(entity instanceof Player)) {
            return;
        }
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
