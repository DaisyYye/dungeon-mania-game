package dungeonmania.goals.concreteGoals;

import dungeonmania.Game;
import dungeonmania.goals.Goal;

public class EnemyGoal extends Goal {
    private int target;

    public EnemyGoal(int target) {
        this.target = target;
    }

    //Defeat at least a certain number of enemies (i.e. ZombieToast, Spider, etc)
    // Only count - does not discriminate type
    //Destroy all spawners (i.e. ZombieToastSpawner)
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
