package dungeonmania.entities.buildables;

import dungeonmania.Game;
import dungeonmania.entities.collectables.Useable;

public class Sceptre extends Buildable implements Useable {
    private int duration;
    private boolean active;

    public Sceptre(int duration) {
        super(null);
        this.duration = duration;
        this.active = false;
    }

    @Override
    public void use(Game game) {
        if (!active) {
            active = true;
            game.setAllMercenariesAllied(true);
        }
    }

    public void tick(Game game) {
        if (active) {
            duration--;
            if (duration < 0) {
                active = false;
                game.checkMercenaryAllegianceStatus();
            }
        }
    }

    public int getDuration() {
        return duration;
    }

    public boolean isActive() {
        return active;
    }

}
