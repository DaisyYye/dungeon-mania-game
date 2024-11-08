package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Switch extends Conductor implements OverlappableEntity {
    // private boolean activated;
    // private int activationTick; //new for Coand

    // private List<Observer> observers = new ArrayList<>();
    public Switch(Position position) {
        super(position.asLayer(Entity.ITEM_LAYER));
    }

    // @Override
    // public void subscribe(Observer observer) {
    //     observers.add(observer);
    // }

    // @Override
    // public void notifyObservers(GameMap map) {
    //     for (Observer observer : observers) {
    //         if (activated) {
    //             observer.update(map);
    //         }
    //     }
    // }

    // @Override
    // public void unsubscribe(Observer observer) {
    //     observers.remove(observer);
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
            int activationTick = map.getGame().getTick();
            setActivated(true, activationTick);
            setActivationTick(map.getGame().getTick());

            for (Observer observer : getObservers()) {
                observer.update(map);
            }
        }
    }

    public void onMovedAway(GameMap map, Entity entity) {
        if (entity instanceof Boulder) {
            int activationTick = map.getGame().getTick();
            setActivated(false, activationTick);
        }
    }
}
