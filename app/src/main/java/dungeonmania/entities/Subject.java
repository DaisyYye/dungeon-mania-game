package dungeonmania.entities;

import dungeonmania.map.GameMap;

public interface Subject {
    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers(GameMap map);
}
