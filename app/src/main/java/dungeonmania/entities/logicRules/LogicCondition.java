package dungeonmania.entities.logicRules;

import dungeonmania.entities.LogicEntity;
import dungeonmania.map.GameMap;

public interface LogicCondition {
    // boolean hasActivatedCondition(LogicEntity entity, Game game); //why no public abstract?
    //idk but no in lab so
    boolean updatedBooleanCondition(LogicEntity entity, GameMap map);
}
