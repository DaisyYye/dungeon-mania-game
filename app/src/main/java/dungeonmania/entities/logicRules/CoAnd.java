package dungeonmania.entities.logicRules;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.entities.Conductor;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class CoAnd implements LogicCondition {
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

        Integer commonTick = null;
        for (Conductor conductor : cardinallyAdjacentEntities) {
            if (conductor.isActivated()) {
                int activationTick = conductor.getActivationTick();
                if (commonTick == null) {
                    commonTick = activationTick;
                } else if (commonTick != activationTick) {
                    return false;
                }
            }
        }

        return commonTick != null;
    }

}
