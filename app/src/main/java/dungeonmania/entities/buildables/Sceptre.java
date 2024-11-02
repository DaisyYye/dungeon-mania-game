package dungeonmania.entities.buildables;

import dungeonmania.Game;
import dungeonmania.entities.collectables.Useable;

public class Sceptre extends Buildable implements Useable {
    private int duration;

    public Sceptre(int duration) {
        super(null);
        this.duration = duration;
    }

    @Override
    public void use(Game game) {
        // can use the sceptre to control their minds without any distance constraint.
        // But the effects only last for a certain number of ticks.
        // This number of ticks begins counting down immediately after the sceptre is used.
        return;
    }

}
