package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.Game;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicConductor;
import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Or implements LogicCondition {
    //the entity will be activated if there is 1 or more cardinally adjacent activated conductor
    List<Entity> cardinallyAdjacentEntities = new ArrayList<>();

    // public List<Entity> findCardinallyAdjacentEntities(GameMap map) {
    //     map.getEntities(LogicConductor.class).
    // }

    //just count 1 and its good to go
    // @Override
    public boolean hasActivatedCondition(LogicEntity entity, Game game) {
        for (Entity e : cardinallyAdjacentEntities) {
            if (e instanceof LogicConductor) {
                if ((LogicConductor e).isActivated()) {
                    return true;
                }
            }
        }
        return false;

    }

}
