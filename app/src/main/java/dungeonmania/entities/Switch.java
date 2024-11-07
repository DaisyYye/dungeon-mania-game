package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.entities.collectables.Bomb;
import dungeonmania.entities.collectables.BombLogical;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Switch extends Conductor implements OverlappableEntity {
    private boolean activated;
    private int activationTick; //new for Coand
    private List<Bomb> bombs = new ArrayList<>(); //obrersiverseereseres
    private List<LightBulb> lightBulbs = new ArrayList<>();
    private List<SwitchDoor> switchDoors = new ArrayList<>();
    private List<BombLogical> bombLogicals = new ArrayList<>();
    private List<Wire> wires = new ArrayList<>();

    private List<Observer> observers = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();

    public Switch(Position position) {
        super(position.asLayer(Entity.ITEM_LAYER));
    }

    public void subscribe(Bomb b) {
        observers.add(b);
    }
    // public void subscribe(Observer observer) {
    //     observers.add(observer);
    // }

    public void notifyObservers(GameMap map) {
        for (Observer observer : observers) {
            if (activated) {
                observer.update(map);
            }
        }
    }
    // public void unsubscribe(Observer observer) {
    //     observers.remove(observer);
    // }

    // private void notifyObservers(GameMap map) {
    //     for (Observer observer : observers) {
    //         observer.update(map, this);
    //     }
    // }
    // public void subscribe(Entity l) {
    //     if (l instanceof Bomb) {
    //         bombs.add((Bomb) l);
    //     } else if (l instanceof LightBulb) {
    //         lightBulbs.add((LightBulb) l);
    //     } else if (l instanceof SwitchDoor) {
    //         switchDoors.add((SwitchDoor) l);
    //     } else if (l instanceof BombLogical) {
    //         bombLogicals.add((BombLogical) l);
    //     } else if (l instanceof Wire) {
    //         wires.add((Wire) l);
    //     }
    // }

    // public void subscribe(Entity entity, GameMap map) {
    //     subscribe(entity);
    //     // bombs.add(bomb); //can only place bombs.. OR LOGICAL BOMBS
    //     if (activated) {
    //         ((Bomb) entity).activate(map);
    //     }

    //     if (entity instanceof BombLogical) {
    //         if (((BombLogical) entity).isActivated()) {
    //             ((BombLogical) entity).activate(map);
    //         }
    //     }
    // }

    public void unsubscribe(Bomb b) {
        observers.remove(b);
    }
    // public void unsubscribe(Entity l) {
    //     if (l instanceof Bomb) {
    //         bombs.remove(l);
    //     } else if (l instanceof LightBulb) {
    //         lightBulbs.remove(l);
    //     } else if (l instanceof SwitchDoor) {
    //         switchDoors.remove(l);
    //     } else if (l instanceof BombLogical) {
    //         bombLogicals.remove(l);
    //     } else if (l instanceof Wire) {
    //         wires.remove((Wire) l);
    //     }
    // }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        return true;
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (entity instanceof Boulder) {
            activated = true;
            activationTick = map.getGame().getTick(); // demeter? I hardly know her HEYOO
            for (Observer observer : observers) {
                observer.update(map);
            }
        }
    }

    public void onMovedAway(GameMap map, Entity entity) {
        if (entity instanceof Boulder) {
            activated = false;
        }
    }

    @Override
    public boolean isActivated() {
        return activated;
    }

    public int getActivationTick() {
        return activationTick;
    }
}
