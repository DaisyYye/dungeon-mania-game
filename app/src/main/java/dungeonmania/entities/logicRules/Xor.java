package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.Game;
import dungeonmania.entities.Entity;
import dungeonmania.entities.Conductor;
import dungeonmania.entities.LogicEntity;

public class Xor implements LogicCondition {
    //the entity will be activated if there is 1 and only 1 cardinally adjacent activated conductor
    public List<Entity> cardinallyAdjacentEntities = new ArrayList<>();

    public boolean hasActivatedCondition(LogicEntity entity, Game game) {
        return cardinallyAdjacentEntities.stream().filter(x -> x.equals(Conductor.class))
                .filter(x -> ((LogicEntity) x).isActivated()).toList().size() == 1;
    }
}
