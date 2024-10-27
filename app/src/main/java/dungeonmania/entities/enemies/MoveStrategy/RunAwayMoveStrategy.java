package dungeonmania.entities.enemies.MoveStrategy;

import dungeonmania.Game;
import dungeonmania.entities.Player;
import dungeonmania.entities.enemies.Enemy;
import dungeonmania.map.GameMap;
import dungeonmania.util.Direction;
import dungeonmania.util.Position;

public class RunAwayMoveStrategy implements MoveStrategy {
    @Override
    public Position getNextPosition(Enemy enemy, Game game) {
        GameMap map = game.getMap();
        Player player = map.getPlayer();
        Position plrDiff = Position.calculatePositionBetween(player.getPosition(), enemy.getPosition());

        Position moveX = (plrDiff.getX() >= 0) ? Position.translateBy(enemy.getPosition(), Direction.RIGHT)
                : Position.translateBy(enemy.getPosition(), Direction.LEFT);
        Position moveY = (plrDiff.getY() >= 0) ? Position.translateBy(enemy.getPosition(), Direction.DOWN)
                : Position.translateBy(enemy.getPosition(), Direction.UP);

        if (plrDiff.getY() == 0 && map.canMoveTo(enemy, moveX))
            return moveX;
        else if (plrDiff.getX() == 0 && map.canMoveTo(enemy, moveY))
            return moveY;
        else if (Math.abs(plrDiff.getX()) >= Math.abs(plrDiff.getY())) {
            if (map.canMoveTo(enemy, moveX))
                return moveX;
            else if (map.canMoveTo(enemy, moveY))
                return moveY;
        } else {
            if (map.canMoveTo(enemy, moveY))
                return moveY;
            else if (map.canMoveTo(enemy, moveX))
                return moveX;
        }
        return enemy.getPosition();
    }

}
