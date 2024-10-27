package dungeonmania.entities.enemies.MoveStrategy;

import dungeonmania.Game;
import dungeonmania.entities.enemies.Enemy;
import dungeonmania.util.Position;

public interface MoveStrategy {
    Position getNextPosition(Enemy enemy, Game game);
}
