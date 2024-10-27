package dungeonmania.entities.enemies.MoveStrategy;

import dungeonmania.Game;
import dungeonmania.entities.Player;
import dungeonmania.entities.enemies.Enemy;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class HostileMoveStrategy implements MoveStrategy {
    @Override
    public Position getNextPosition(Enemy enemy, Game game) {
        GameMap map = game.getMap();
        Player player = game.getPlayer();
        return map.dijkstraPathFind(enemy.getPosition(), player.getPosition(), enemy);
    }

}
