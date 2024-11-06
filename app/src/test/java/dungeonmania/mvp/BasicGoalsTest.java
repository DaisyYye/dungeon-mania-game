package dungeonmania.mvp;

import dungeonmania.DungeonManiaController;
import dungeonmania.response.models.DungeonResponse;
import dungeonmania.response.models.EntityResponse;
import dungeonmania.util.Direction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BasicGoalsTest {
    @Test
    @Tag("13-1")
    @DisplayName("Test achieving a basic exit goal")
    public void exit() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_exit", "c_basicGoalsTest_exit");

        // move player to right
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":exit"));

        // move player to exit
        res = dmc.tick(Direction.RIGHT);

        // assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-2")
    @DisplayName("Test achieving a basic boulders goal")
    public void oneSwitch() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_oneSwitch", "c_basicGoalsTest_oneSwitch");

        // move player to right
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":boulders"));

        // move boulder onto switch
        res = dmc.tick(Direction.RIGHT);

        // assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-3")
    @DisplayName("Test achieving a boulders goal where there are five switches")
    public void fiveSwitches() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_fiveSwitches", "c_basicGoalsTest_fiveSwitches");

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":boulders"));

        // move first four boulders onto switch
        res = dmc.tick(Direction.DOWN);
        res = dmc.tick(Direction.UP);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.DOWN);
        res = dmc.tick(Direction.UP);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.DOWN);
        res = dmc.tick(Direction.UP);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.DOWN);
        res = dmc.tick(Direction.UP);
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":boulders"));

        // move last boulder onto switch
        res = dmc.tick(Direction.DOWN);

        // assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-4")
    @DisplayName("Test achieving a basic treasure goal")
    public void treasure() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_treasure", "c_basicGoalsTest_treasure");

        // move player to right
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":treasure"));

        // collect treasure
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "treasure").size());

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":treasure"));

        // collect treasure
        res = dmc.tick(Direction.RIGHT);
        assertEquals(2, TestUtils.getInventory(res, "treasure").size());

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":treasure"));

        // collect treasure
        res = dmc.tick(Direction.RIGHT);
        assertEquals(3, TestUtils.getInventory(res, "treasure").size());

        // assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    //     // Function Stubs for JUnit Tests Task2a
    @Test
    @Tag("13-5-1")
    @DisplayName("Test achieving a basic enemy goal - spiders / no spawners")
    public void enemy1() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyOneSpider", "c_basicGoalsTest_enemyOneSpider");
        List<EntityResponse> entities = res.getEntities();

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "spider"));

        // defeat (1) spider
        res = dmc.tick(Direction.RIGHT);
        List<EntityResponse> entitiesNow = res.getEntities();

        // assert no spawners present
        assertTrue(TestUtils.countEntityOfType(entitiesNow, "zombie_toast_spawner") == 0);

        // assert that the (1) spider was defeated
        assertTrue(TestUtils.countEntityOfType(entitiesNow, "spider") == 0);

        //assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-5-2")
    @DisplayName("Test achieving a basic enemy goal - mercenary / no spawners")
    public void enemy2() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyOneMercenary", "c_basicGoalsTest_enemyOneMercenary");

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));

        // defeat (1) mercenary
        List<EntityResponse> entities = res.getEntities();
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "mercenary"));

        res = dmc.tick(Direction.RIGHT);
        List<EntityResponse> entitiesNow = res.getEntities();

        // assert no spawners present
        assertTrue(TestUtils.countEntityOfType(entitiesNow, "zombie_toast_spawner") == 0);

        // assert goal met
        assertTrue(TestUtils.countEntityOfType(entitiesNow, "mercenary") == 0);
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-5-3")
    @DisplayName("Test achieving a basic enemy goal - zombietoast / zombietoast spawners")
    public void enemy3() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyOneZombie", "c_basicGoalsTest_enemyOneZombie");

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));

        // defeat (1) mercenary
        List<EntityResponse> entities = res.getEntities();
        String spawnerId = TestUtils.getEntities(res, "zombie_toast_spawner").get(0).getId();
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "zombie_toast"));

        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);

        assertTrue(TestUtils.countEntityOfType(res.getEntities(), "zombie_toast") == 0);

        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);

        // assert spawner destroyed
        res = assertDoesNotThrow(() -> dmc.interact(spawnerId));
        assertTrue(TestUtils.countEntityOfType(res.getEntities(), "zombie_toast_spawner") == 0);

        // assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-5-4")
    @DisplayName("Test achieving a basic enemy goal - 3 spiders / no spawners")
    public void enemy4() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyMultiSpider", "c_basicGoalsTest_enemyMultiSpider");
        List<EntityResponse> entities = res.getEntities();

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(3, TestUtils.countEntityOfType(entities, "spider"));

        // defeat (1) spider
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "spider"));

        // defeat (2) spider
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(""));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "spider"));

        // defeat (3) spider
        res = dmc.tick(Direction.RIGHT);

        // assert no spawners present + goal met
        assertTrue(TestUtils.countEntityOfType(res.getEntities(), "zombie_toast_spawner") == 0);
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "spider"));

        //assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-5-5")
    @DisplayName("Test achieving a basic enemy goal - 3 mercenary / no spawners")
    public void enemy5() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyMultiMercenary",
                "c_basicGoalsTest_enemyMultiMercenary");
        List<EntityResponse> entities = res.getEntities();

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(3, TestUtils.countEntityOfType(entities, "mercenary"));

        // defeat (2) mercenary
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "mercenary"));

        // defeat (2) mercenary
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(""));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "mercenary"));

        // defeat (3) mercenary
        res = dmc.tick(Direction.RIGHT);

        // assert no spawners present + goal met
        assertTrue(TestUtils.countEntityOfType(entities, "zombie_toast_spawner") == 0);
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "mercenary"));

        //assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-5-6")
    @DisplayName("Test achieving a basic enemy goal - 3 zombietoast / zombietoast spawners")
    public void enemy6() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyMultiZombie", "c_basicGoalsTest_enemyMultiZombie");
        List<EntityResponse> entities = res.getEntities();
        String spawnerId = TestUtils.getEntities(res, "zombie_toast_spawner").get(0).getId();

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(3, TestUtils.countEntityOfType(entities, "zombie_toast"));

        // defeat (1) zombie_toast
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(2, getNumKilled(res));

        // defeat (2) zombie_toast
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));

        // defeat (3) zombie_toast
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);

        // destroy spawner
        assertTrue(TestUtils.countEntityOfType(res.getEntities(), "zombie_toast_spawner") == 1);

        // assert no spawners present
        assertEquals(1, TestUtils.getEntities(res, "zombie_toast_spawner").size());
        res = assertDoesNotThrow(() -> dmc.interact(spawnerId));
        assertTrue(TestUtils.countEntityOfType(res.getEntities(), "zombie_toast_spawner") == 0);
        assertTrue(getNumKilled(res) >= 3);
        assertEquals(3, getNumKilled(res));

        //assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    @Test
    @Tag("13-5-7")
    @DisplayName("Test achieving a basic enemy goal - 1 spider + 1 mercenary + 1 zombietoast / no spawners")
    public void enemy7() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_basicGoalsTest_enemyMultiple", "c_basicGoalsTest_enemyMultiple");
        List<EntityResponse> entities = res.getEntities();

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "player"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "mercenary"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "spider"));
        assertEquals(1, TestUtils.countEntityOfType(entities, "zombie_toast"));

        // defeat spider
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(":enemies"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "mercenary"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "spider"));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "zombie_toast"));

        // defeat mercenary
        res = dmc.tick(Direction.RIGHT);

        // assert goal not met
        assertTrue(TestUtils.getGoals(res).contains(""));
        assertEquals(1, TestUtils.countEntityOfType(res.getEntities(), "player"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "mercenary"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "spider"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "zombie_toast"));

        // defeat zombie_toast
        res = dmc.tick(Direction.RIGHT);

        // assert no spawners present + goal met
        assertTrue(TestUtils.countEntityOfType(entities, "zombie_toast_spawner") == 0);
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "mercenary"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "spider"));
        assertEquals(0, TestUtils.countEntityOfType(res.getEntities(), "zombie_toast"));

        //assert goal met
        assertEquals("", TestUtils.getGoals(res));
    }

    private int getNumKilled(DungeonResponse res) {
        // If we have had x battles and the player is still alive, we must have killed x spiders
        return res.getBattles().size();
    }
}
