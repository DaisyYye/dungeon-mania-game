package dungeonmania.entities.enemies.MoveStrategy;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import dungeonmania.Game;
import dungeonmania.entities.enemies.Enemy;
import dungeonmania.util.Position;
import dungeonmania.map.GameMap;

public class RandomMovementStrategy implements MoveStrategy {
    private Random randGen = new Random();

    @Override
    public Position getNextPosition(Enemy enemy, Game game) {
        GameMap map = game.getMap();
        List<Position> positions = enemy.getPosition().getCardinallyAdjacentPositions();
        positions = positions.stream().filter(p -> map.canMoveTo(enemy, p)).collect(Collectors.toList());

        if (positions.isEmpty()) {
            return enemy.getPosition();
        } else {
            return positions.get(randGen.nextInt(positions.size()));
        }
    }
}
