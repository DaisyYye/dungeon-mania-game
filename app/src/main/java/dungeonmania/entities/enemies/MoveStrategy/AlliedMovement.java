package dungeonmania.entities.enemies.MoveStrategy;

import dungeonmania.Game;
import dungeonmania.entities.Player;
import dungeonmania.entities.enemies.Enemy;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class AlliedMovement implements MoveStrategy {
    private boolean isAdjacentToPlayer;

    public AlliedMovement(boolean isAdjacentToPlayer) {
        this.isAdjacentToPlayer = isAdjacentToPlayer;
    }

    @Override
    public Position getNextPosition(Enemy enemy, Game game) {
        GameMap map = game.getMap();
        Player player = game.getPlayer();
        Position nextPos = null;

        if (isAdjacentToPlayer) {
            nextPos = player.getPreviousDistinctPosition();
        } else {
            nextPos = map.dijkstraPathFind(enemy.getPosition(), player.getPosition(), enemy);
            if (Position.isAdjacent(player.getPosition(), nextPos)) {
                isAdjacentToPlayer = true;
            }
        }

        return nextPos;
    }

    public void setAdjacentToPlayer(boolean isAdjacentToPlayer) {
        this.isAdjacentToPlayer = isAdjacentToPlayer;
    }

}
