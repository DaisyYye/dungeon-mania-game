package dungeonmania.entities.logicRules;

import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;

public interface LogicCondition {
    boolean updatedBooleanCondition(LogicEntity entity, GameMap map);
}
