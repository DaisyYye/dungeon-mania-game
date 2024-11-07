package dungeonmania.entities;

import dungeonmania.map.GameMap;

public interface ObserverSubject {
    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers(GameMap map);
}
