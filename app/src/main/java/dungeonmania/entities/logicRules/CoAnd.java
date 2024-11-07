package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dungeonmania.entities.Conductor;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class CoAnd implements LogicCondition {
    //the entity will only be activated if there are 2 or more cardinally adjacent activated conductors, which are
    //all activated on the same tick, e.g.
    //if a switch activates two wires that are both cardinally adjacent to a logical entity with
    //the CO_AND condition, it should be activated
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

        Map<Integer, Integer> tickCount = new HashMap<>();

        for (Conductor conductor : cardinallyAdjacentEntities) {
            if (conductor.isActivated()) {
                int tick = conductor.getActivationTick();
                tickCount.put(tick, tickCount.getOrDefault(tick, 0) + 1);
            }
        }

        for (int count : tickCount.values()) {
            if (count >= 2) {
                return true;
            }
        }

        return false;
    }

}
