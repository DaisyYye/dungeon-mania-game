package dungeonmania.mvp;

import dungeonmania.DungeonManiaController;
import dungeonmania.response.models.DungeonResponse;
import dungeonmania.util.Direction;
import dungeonmania.util.Position;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SceptreTest {
    @Test
    @Tag("0-5")
    @DisplayName("Dryrun for sunstone and more buildables")
    public void dryrunSunstoneAndBuildables() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_dryrun_sunstoneAndBuildables", "c_dryrun_sunstoneAndBuildables");
        assertTrue(TestUtils.countType(res, "sun_stone") == 2);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);

        assertEquals(2, TestUtils.getInventory(res, "sun_stone").size());
        assertEquals(1, TestUtils.getInventory(res, "wood").size());

        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(0, TestUtils.getInventory(res, "midnight_armour").size());
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());
        res = assertDoesNotThrow(() -> dmc.build("midnight_armour"));
        assertEquals(1, TestUtils.getInventory(res, "midnight_armour").size());

    }

    @Test
    @Tag("17-1")
    @DisplayName("Test Sceptre can be built by wood + key + sunstone")
    public void buildSceptre() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_BuildSceptre", "c_SceptreTest_BuildSceptre");
        // By wood + key + sunstone
        // Pick up Wood
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "wood").size());

        // Pick up Key
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "key").size());

        // Pick up Sunstone
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());

        // Build Sceptre
        assertEquals(0, TestUtils.getInventory(res, "sceptre").size());
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());

        // Materials used in construction disappear from inventory
        assertEquals(0, TestUtils.getInventory(res, "wood").size());
        assertEquals(0, TestUtils.getInventory(res, "key").size());
        assertEquals(0, TestUtils.getInventory(res, "sunstone").size());

    }

    @Test
    @Tag("17-2")
    @DisplayName("Test Sceptre can be built by 2 arrows + key + sunstone")
    public void buildSceptrewithArrows() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_BuildSceptrewithArrows",
                "c_SceptreTest_BuildSceptrewithArrows");
        // 2 arrows + key + sunstone
        // Pick up Arrows x2
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        assertEquals(2, TestUtils.getInventory(res, "arrow").size());

        // Pick up Key
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "key").size());

        // Pick up Sunstone
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());

        // Build Sceptre
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());

        // Materials used in construction disappear from inventory
        assertEquals(0, TestUtils.getInventory(res, "arrow").size());
        assertEquals(0, TestUtils.getInventory(res, "key").size());
        assertEquals(0, TestUtils.getInventory(res, "sun_stone").size());
    }

    @Test
    @Tag("17-3")
    @DisplayName("Test Sceptre can be built by  1 wood + treasure + sunstone")
    public void buildSceptrewithTreasure() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_BuildSceptrewithTreasure",
                "c_SceptreTest_BuildSceptrewithTreasure");
        // 1 wood + treasure + sunstone
        // Pick up Wood
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "wood").size());

        // Pick up Treasure
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "treasure").size());

        // Pick up Sunstone
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());

        // Build Sceptre
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());

        // Materials used in construction disappear from inventory
        assertEquals(0, TestUtils.getInventory(res, "wood").size());
        assertEquals(0, TestUtils.getInventory(res, "treasure").size());
        assertEquals(0, TestUtils.getInventory(res, "sun_stone").size());
    }

    @Test
    @Tag("17-4")
    @DisplayName("Test Sceptre can be built by  1 wood + 2 sunstone")
    public void buildSceptrewithTwoSunStones() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_BuildSceptrewithTwoSunStones",
                "c_SceptreTest_BuildSceptrewithTwoSunStones");
        // 1 wood + sunstone + sunston, one is consumed the other remained
        // Pick up Wood
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "wood").size());

        // Pick up Sunstone x2
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        assertEquals(2, TestUtils.getInventory(res, "sun_stone").size());

        // Build Sceptre
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());

        // Check that one Sunstone remains
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());
        assertEquals(0, TestUtils.getInventory(res, "wood").size());
    }

    @Test
    @Tag("17-5")
    @DisplayName("Test Sceptre can mind control without distance limitation")
    public void mindControlSceptre() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_MindControl", "c_SceptreTest_MindControl");

        String mercId = TestUtils.getEntitiesStream(res, "mercenary").findFirst().get().getId();
        assertEquals(new Position(9, 9), getMercPos(res));
        assertEquals(0, TestUtils.getInventory(res, "sceptre").size());
        // Pick up Wood
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "wood").size());

        // Pick up Sunstone x2
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        assertEquals(2, TestUtils.getInventory(res, "sun_stone").size());

        // Build Sceptre
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());

        assertEquals(new Position(9, 5), getMercPos(res));
        // achieve bribe
        res = assertDoesNotThrow(() -> dmc.interact(mercId));

        // walk into mercenary, a battle does not occur
        res = dmc.tick(Direction.DOWN);
        res = dmc.tick(Direction.DOWN);
        assertEquals(0, res.getBattles().size());
    }

    @Test
    @Tag("17-6")
    @DisplayName("Test Sceptre's mind control duration")
    public void mindControlSceptreDuration() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_MindControlDuration", "c_SceptreTest_MindControlDuration");

        String mercId = TestUtils.getEntitiesStream(res, "mercenary").findFirst().get().getId();
        assertEquals(0, TestUtils.getInventory(res, "sceptre").size());
        assertEquals(new Position(6, 6), getMercPos(res));
        // Pick up Wood
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "wood").size());

        // Pick up Sunstone x2
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        assertEquals(2, TestUtils.getInventory(res, "sun_stone").size());

        // Build Sceptre
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());
        assertEquals(new Position(6, 2), getMercPos(res));

        //         Tick 1 - player's turn: Player mind controls enemy.
        //         Tick 1 - enemy's turn: Enemy is mind controlled.
        res = assertDoesNotThrow(() -> dmc.interact(mercId));
        assertEquals(0, res.getBattles().size());
        res = dmc.tick(Direction.RIGHT);
        assertEquals(new Position(4, 0), getPlayerPos(res));
        assertEquals(new Position(6, 0), getMercPos(res));
        //         Tick 2 - player's turn: Player moves.
        //         Tick 2 - enemy's turn: Enemy is mind controlled.
        res = dmc.tick(Direction.RIGHT);
        assertEquals(0, res.getBattles().size());
        assertEquals(new Position(5, 0), getPlayerPos(res));
        assertEquals(new Position(5, 0), getMercPos(res));

        //         Tick 3 - player's turn: Player moves.
        //         Tick 3 - enemy's turn: Enemy is no longer mind controlled
        res = dmc.tick(Direction.RIGHT);

        assertEquals(1, res.getBattles().size());
    }

    @Test
    @Tag("17-7")
    @DisplayName("Test Bribed Mercenary Remains Allied After Sceptre Duration Ends")
    public void bribedMercenaryRemainsAlliedAfterSceptreDurationEnds() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_SceptreTest_BribedRemainsAllied", "c_SceptreTest_BribedRemainsAllied");

        // Find two mercenaries: one to be bribed, one to be temporarily controlled
        String mercId = TestUtils.getEntitiesStream(res, "mercenary").findFirst().get().getId();
        String alliedeMercId = TestUtils.getEntitiesStream(res, "mercenary").skip(1).findFirst().get().getId();
        assertEquals(new Position(9, 9), TestUtils.getEntities(res, "mercenary").get(0).getPosition());
        assertEquals(new Position(1, 2), TestUtils.getEntities(res, "mercenary").get(1).getPosition());

        // Pick up treasure and bribe the first mercenary
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "treasure").size());
        assertEquals(new Position(1, 1), TestUtils.getEntities(res, "mercenary").get(1).getPosition());
        res = assertDoesNotThrow(() -> dmc.interact(alliedeMercId));

        // Building the Sceptre
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        res = dmc.tick(Direction.RIGHT);
        res = assertDoesNotThrow(() -> dmc.build("sceptre"));
        assertEquals(1, TestUtils.getInventory(res, "sceptre").size());

        // Use Sceptre on the second mercenary
        res = assertDoesNotThrow(() -> dmc.interact(mercId));

        // 3 ticks for this test
        res = dmc.tick(Direction.RIGHT); // Tick 1 - Still controlled by Sceptre
        res = dmc.tick(Direction.RIGHT); // Tick 2 - Still controlled by Sceptre
        res = dmc.tick(Direction.RIGHT); // Tick 3 - Sceptre duration ends

        // Verify that the bribed mercenary remains allied
        // Ally follows the player
        res = dmc.tick(Direction.LEFT);
        assertEquals(new Position(6, 0), getPlayerPos(res));
        assertEquals(new Position(7, 0), TestUtils.getEntities(res, "mercenary").get(1).getPosition());

        res = dmc.tick(Direction.DOWN);
        assertEquals(new Position(6, 1), getPlayerPos(res));
        assertEquals(new Position(6, 0), TestUtils.getEntities(res, "mercenary").get(1).getPosition());

        res = dmc.tick(Direction.DOWN);
        assertEquals(new Position(6, 2), getPlayerPos(res));
        assertEquals(new Position(6, 1), TestUtils.getEntities(res, "mercenary").get(1).getPosition());
    }

    private Position getMercPos(DungeonResponse res) {
        return TestUtils.getEntities(res, "mercenary").get(0).getPosition();
    }

    private Position getPlayerPos(DungeonResponse res) {
        return TestUtils.getEntities(res, "player").get(0).getPosition();
    }

}
