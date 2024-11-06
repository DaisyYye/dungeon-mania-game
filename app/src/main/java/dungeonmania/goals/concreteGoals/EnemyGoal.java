package dungeonmania.goals.concreteGoals;

import dungeonmania.Game;
import dungeonmania.goals.Goal;

public class EnemyGoal extends Goal {
    private int target;

    public EnemyGoal(int target) {
        this.target = target;
    }

    @Override
    public boolean achieved(Game game) {
        System.err.println(game.getEnemiesDefeatedCount() + " " + target + " " + game.spawnersPresent());
        return (game.getEnemiesDefeatedCount() >= target) && (game.spawnersPresent() <= 0);
    }

    @Override
    public String toString(Game game) {
        if (this.achieved(game)) {
            return "";
        }
        return ":enemies";
    }
}
