package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.entities.Entity;
import dungeonmania.entities.Conductor;
import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Or implements LogicCondition {
    //the entity will be activated if there is 1 or more cardinally adjacent activated conductor
    public List<Conductor> findNeighbours(LogicEntity entity, GameMap map) {
        List<Conductor> allConductors = map.getEntities(Conductor.class);
        List<Conductor> adjConductors = new ArrayList<>();

        for (Conductor conductor : allConductors) {
            if (Position.isAdjacent(conductor.getPosition(), ((Entity) entity).getPosition())) {
                adjConductors.add(conductor);
            }
        }

        return adjConductors;
    }

    //just count 1 and its good to go
    @Override
    public boolean updatedBooleanCondition(LogicEntity entity, GameMap map) {
        List<Conductor> cardinallyAdjacentEntities = findNeighbours(entity, map);

        for (Entity e : cardinallyAdjacentEntities) {
            if (e instanceof Conductor) {
                if (((Conductor) e).isActivated()) {
                    return true;
                }
            }
        }
        return false;

        // return findNeighbours(map).stream()
        // .filter(e -> e instanceof Conductor)
        // .anyMatch(e -> ((Conductor) e).isActivated());
    }
}
