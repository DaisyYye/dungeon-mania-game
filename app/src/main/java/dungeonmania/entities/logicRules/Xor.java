package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.entities.Entity;
import dungeonmania.entities.Conductor;
import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Xor implements LogicCondition {
    //the entity will be activated if there is 1 and only 1 cardinally adjacent activated conductor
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
        activeConductors = 0;
        for (Conductor e : cardinallyAdjacentEntities) {
            if (((Conductor) e).isActivated()) {
                activeConductors++;
            }
        }

        return activeConductors == 1;
        // return cardinallyAdjacentEntities.stream().filter(x -> x.equals(Conductor.class))
        //         .filter(x -> ((LogicEntity) x).isActivated()).toList().size() == 1;
    }
}
