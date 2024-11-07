package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.Game;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicConductor;
import dungeonmania.entities.LogicEntity;

public class CoAnd implements LogicCondition {
    //the entity will only be activated if there are 2 or more cardinally adjacent activated conductors, which are all activated on the same tick, e.g. 
    //if a switch activates two wires that are both cardinally adjacent to a logical entity with the CO_AND condition, it should be activated.
    public List<Entity> cardinallyAdjacentEntities = new ArrayList<>();
    public int activeConductors = 0;

    @Override

    public boolean hasActivatedCondition(LogicEntity entity, Game game) {
        if (cardinallyAdjacentEntities.size() < 2) {
            return false;
        }

        List<LogicConductor> conductors = new ArrayList<>();

        for (Entity e : cardinallyAdjacentEntities) {
            if (e instanceof LogicConductor) {
                if ((LogicConductor e).isActivated()) {
                    conductors.add(e);
                    activeConductors++;
                }
            }
        }

        for (LogicConductor e : conductors) {
            conductors.stream().filter(x -> x.getActivationTick()).allMatch(e.getActivationTick());

            if (conductors.size() >= 2) {
                return true;
            }

        }

        return false;
    }

}
