package dungeonmania.entities.collectables;

import dungeonmania.util.Position;

public class SunStone extends Treasure {
    public SunStone(Position position) {
        super(position);
    }
    // special form of treasure
    // can be picked up by the player
    // Can be used to open doors.

    // Can also be used interchangeably with treasure or keys when building entities
    // (if the player possesses enough treasure or keys those should be preferred when crafting)

    // counts towards the treasure goal
    //  cannot be used to bribe mercenaries or assassins

    // When used for opening doors, or when replacing another material
    // such as a key or treasure in building entities, retained after use.
    // When used as a listed ingredient in crafting, it is consumed.
}
