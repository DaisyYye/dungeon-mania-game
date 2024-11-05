package dungeonmania.goals;

import org.json.JSONArray;
import org.json.JSONObject;

import dungeonmania.goals.concreteGoals.AndGoal;
import dungeonmania.goals.concreteGoals.BouldersGoal;
import dungeonmania.goals.concreteGoals.EnemyGoal;
import dungeonmania.goals.concreteGoals.ExitGoal;
import dungeonmania.goals.concreteGoals.OrGoal;
import dungeonmania.goals.concreteGoals.TreasureGoal;

public class GoalFactory {
    public static Goal createGoal(JSONObject jsonGoal, JSONObject config) {
        JSONArray subgoals;
        switch (jsonGoal.getString("goal")) {
        case "AND":
            subgoals = jsonGoal.getJSONArray("subgoals");
            return createAndGoal(createGoal(subgoals.getJSONObject(0), config),
                    createGoal(subgoals.getJSONObject(1), config));
        case "OR":
            subgoals = jsonGoal.getJSONArray("subgoals");
            return createOrGoal(createGoal(subgoals.getJSONObject(0), config),
                    createGoal(subgoals.getJSONObject(1), config));
        case "exit":
            return createExitGoal();
        case "boulders":
            return createBouldersGoal();
        case "treasure":
            int treasureGoal = config.optInt("treasure_goal", 1);
            return createTreasureGoal(treasureGoal);
        case "enemies":
            int enemyGoal = config.optInt("enemy_goal", 1);
            return createEnemyGoal(enemyGoal);
        default:
            return null;
        }
    }

    public static ExitGoal createExitGoal() {
        System.err.println("when??");
        return new ExitGoal();
    }

    public static BouldersGoal createBouldersGoal() {
        return new BouldersGoal();
    }

    public static TreasureGoal createTreasureGoal(int target) {
        return new TreasureGoal(target);
    }

    public static EnemyGoal createEnemyGoal(int target) {
        return new EnemyGoal(target);
    }

    public static AndGoal createAndGoal(Goal goal1, Goal goal2) {
        return new AndGoal(goal1, goal2);
    }

    public static OrGoal createOrGoal(Goal goal1, Goal goal2) {
        return new OrGoal(goal1, goal2);
    }
}
