package dungeonmania.entities.logicRules;

import dungeonmania.Game;
import dungeonmania.entities.LogicEntity;

public interface LogicCondition {
    boolean hasActivatedCondition(LogicEntity entity, Game game); //why no public abstract?
                                                                  //idk but no in lab so
}
