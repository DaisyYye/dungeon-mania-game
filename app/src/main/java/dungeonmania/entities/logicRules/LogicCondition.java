package dungeonmania.entities.logicRules;

import dungeonmania.Game;
import dungeonmania.entities.LogicEntity;

public interface LogicCondition {
    Boolean logicRulesCondition(LogicEntity entity, Game game);
}
