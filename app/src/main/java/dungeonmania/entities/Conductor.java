package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class Conductor extends Entity implements ObserverSubject {
    private boolean activated;
    private int activationTick;

    private List<Observer> observers = new ArrayList<>();

    public Conductor(Position position) {
        super(position);
    }

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(GameMap map) {
        for (Observer observer : observers) {
            if (isActivated()) {
                observer.update(map);
            }
        }
    }

    // for coand
    public int getActivationTick() {
        return activationTick;
    }

    // conductors go active
    public boolean isActivated() {
        return activated;
    }

    public void setActivated(boolean activated, int activationTick) {
        this.activated = activated;
        this.activationTick = activationTick;
    }

    public void setActivationTick(int activationTick) {
        this.activationTick = activationTick;
    }

    public List<Observer> getObservers() {
        return observers;
    }

    // public void setObservers(List<Observer> observers) {
    //     this.observers = observers;
    // }

}
