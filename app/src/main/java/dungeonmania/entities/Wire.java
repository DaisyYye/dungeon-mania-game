package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.entities.collectables.Bomb;
// import dungeonmania.entities.collectables.Bomb;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Wire extends Conductor implements Observer {
    // private boolean activated;
    // private List<Bomb> bombs = new ArrayList<>();
    private List<Conductor> neighbours = new ArrayList<>();

    public Wire(Position position) {
        super(position.asLayer(Entity.ITEM_LAYER));
        setActivated(false);
    }

    public List<Conductor> findNeighbours(GameMap map) {
        neighbours = map.getEntities(Conductor.class);

        List<Conductor> neighboursTemp = new ArrayList<>();

        for (Conductor c : neighbours) {
            if (Position.isAdjacent(c.getPosition(), getPosition())) {
                neighboursTemp.add(c);
            }
        }

        neighbours = neighboursTemp;

        return neighbours;
    }

    public void activateWire() {
        for (Conductor c : neighbours) {
            if (c.isActivated()) {
                setActivated(true);
                return;
            }
        }
    }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        return true;
    }
}
