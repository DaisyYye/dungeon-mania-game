package dungeonmania.entities.collectables.bombState;

import dungeonmania.entities.collectables.Bomb;

public abstract class BombState {
    private Bomb bomb;

    public BombState(Bomb bomb) {
        this.bomb = bomb;
    }

    protected Bomb getBomb() {
        return bomb;
    }
}
