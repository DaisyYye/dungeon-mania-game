package dungeonmania.entities.buildables;

import dungeonmania.Game;

public class MidnightArmour extends Buildable {
    private double attack;
    private double defense;

    public MidnightArmour(int attack, int defense) {
        super(null);
        this.attack = attack;
        this.defense = defense;
    }

    public double getAttack() {
        return attack;
    }

    public double getDefense() {
        return defense;
    }

    @Override
    public void use(Game game) {
        game.getPlayer().wear(this);
    }

}
