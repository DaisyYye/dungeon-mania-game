package dungeonmania.entities.collectables;

import dungeonmania.util.Position;

public class SunStone extends Treasure {
    public SunStone(Position position) {
        super(position);
    }

    @Override
    public boolean canBeUsedForBribe() {
        return false;
    }

    // Can also be used interchangeably with treasure or keys when building entities
    // (if the player possesses enough treasure or keys those should be preferred when crafting)
    // When used replacing another material
    // such as a key or treasure in building entities, retained after use.
    // When used as a listed ingredient in crafting, it is consumed.

}
