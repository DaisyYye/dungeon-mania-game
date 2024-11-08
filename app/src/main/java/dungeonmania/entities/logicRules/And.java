package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.entities.Conductor;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class And implements LogicCondition {
    //the entity is activated if all cardinally adjacent conductors are activated.
    //Furthermore, there must be at least 2 cardinally adjacent conductor
    private int activeConductors = 0;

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

    @Override
    public boolean updatedBooleanCondition(LogicEntity entity, GameMap map) {
        List<Conductor> cardinallyAdjacentEntities = findNeighbours(entity, map);

        if (cardinallyAdjacentEntities.size() < 2) {
            return false;
        }
        activeConductors = 0;
        for (Conductor e : cardinallyAdjacentEntities) {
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
