package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.Game;
import dungeonmania.entities.Conductor;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicEntity;

public class And implements LogicCondition {
    //the entity is activated if all cardinally adjacent conductors are activated. 
    //Furthermore, there must be at least 2 cardinally adjacent conductors
    public List<Entity> cardinallyAdjacentEntities = new ArrayList<>();
    public int activeConductors = 0;

    public boolean hasActivatedCondition(LogicEntity entity, Game game) {
        if (cardinallyAdjacentEntities.size() < 2) {
            return false;
        }

        for (Entity e : cardinallyAdjacentEntities) {
            if (e instanceof Conductor) {
                if (((Conductor) e).isActivated()) {
                    activeConductors++;
                }
            }
        }

        if (activeConductors == (cardinallyAdjacentEntities.size())) {
            return true;
        }

        return false;
    }

}
