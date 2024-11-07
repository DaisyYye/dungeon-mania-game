// package dungeonmania.mvp;

// import dungeonmania.DungeonManiaController;
// import dungeonmania.response.models.DungeonResponse;
// import dungeonmania.util.Direction;
// import dungeonmania.util.Position;

// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Tag;
// import org.junit.jupiter.api.Test;

// import static org.junit.jupiter.api.Assertions.*;

// public class LogicalRulesTest {
//     @Test
//     @Tag("21-1")
//     @DisplayName("Test basic logic of AND logical lightbulb")
//     public void basicANDentity() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicalRulesTest_basicANDentity",
//          "c_LogicalRulesTest_basicANDentity");

//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate switch 1
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 1), getPlayerPos(res));

//         // AND light bulb is off
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves another boulder to activate switch2
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 0), getPlayerPos(res));

//         // AND light bulb is on
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_off").size());
//     }

//     @Test
//     @Tag("21-2")
//     @DisplayName("Test basic logic of XOR logical lightbulb")
//     public void basicXORentity() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicalRulesTest_basicXORentity",
//          "c_LogicalRulesTest_basicXORentity");

//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate switch 1
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 1), getPlayerPos(res));

//         // XOR light bulb is on
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves another boulder to activate switch2
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 0), getPlayerPos(res));

//         // XOR light bulb is off
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//     }

//     @Test
//     @Tag("21-3")
//     @DisplayName("Test activate logic of COAND logical lightbulb")
//     public void activateCOANDentity() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicalRulesTest_basicCOANDentity",
//          "c_LogicalRulesTest_basicCOANDentity");

//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate the middle switch
//         // that will also activate the bulb's cardinally adjacent wires on the same tick
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(3, 1), getPlayerPos(res));

//         // COAND light bulb is on
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Moving the other boulder should not turn off the light
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 1), getPlayerPos(res));

//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_off").size());

//     }

//     @Test
//     @Tag("21-4")
//     @DisplayName("Test logic of COAND logical lightbulb")
//     public void cannotActivateCOANDentity() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicalRulesTest_basicCOANDentity",
//          "c_LogicalRulesTest_basicCOANDentity");

//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves the (1, 0) boulder to activate the top switch
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 1), getPlayerPos(res));
//         // light bulb remains off
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player activate the middle switch
//         assertEquals(new Position(1, 0), getPlayerPos(res));
//         res = dmc.tick(Direction.DOWN);
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(3, 1), getPlayerPos(res));

//         // light bulb remains off
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());
//     }

//     @Test
//     @Tag("21-5")
//     @DisplayName("Test logic of an AND logical bomb")
//     public void logicalANDBomb() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicalRulesTest_ANDBomb",
//          "c_LogicalRulesTest_ANDBomb");
//         assertEquals(1, TestUtils.getEntities(res, "bomb").size());

//         // Player moves boulder to activate switch 1
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(3, 1), getPlayerPos(res));

//         // AND bomb didnt explode
//         assertEquals(1, TestUtils.getEntities(res, "bomb").size());
//         assertEquals(1, TestUtils.getEntities(res, "wall").size());
//         assertEquals(1, TestUtils.getEntities(res, "player").size());

//         // Player moves aonther boulder to activate switch 2
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.DOWN);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(3, 2), getPlayerPos(res));

//         // Condition met, AND bomb explode
//         assertEquals(0, TestUtils.getEntities(res, "bomb").size());
//         assertEquals(0, TestUtils.getEntities(res, "wall").size());
//         assertEquals(1, TestUtils.getEntities(res, "player").size());

//     }

//     @Test
//     @Tag("21-6")
//     @DisplayName("Test logic of an AND logical switch door")
//     public void logicalANDSwitchDoor() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicalRulesTest_logicalANDSwitchDoor",
//                 "c_LogicalRulesTest_logicalANDSwitchDoor");

//         assertEquals(1, TestUtils.getEntities(res, "switch_door").size());

//         // Player moves boulder to activate bottom switch
//         res = dmc.tick(Direction.DOWN);
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(3, 3), getPlayerPos(res));

//         // try to walk through door and fail
//         Position pos = TestUtils.getEntities(res, "player").get(0).getPosition();
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(pos, TestUtils.getEntities(res, "player").get(0).getPosition());
//         assertEquals(0, TestUtils.getEntities(res, "treasure").size());

//         assertEquals(new Position(3, 2), getPlayerPos(res));
//         // Player moves aonther boulder to activate top switch
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(3, 1), getPlayerPos(res));
//         res = dmc.tick(Direction.DOWN);
//         res = dmc.tick(Direction.RIGHT);
//         res = dmc.tick(Direction.RIGHT);

//         // Condition met, AND bomb door opens
//         assertNotEquals(pos, TestUtils.getEntities(res, "player").get(0).getPosition());
//         assertEquals(1, TestUtils.getEntities(res, "treasure").size());

//     }

//     private Position getPlayerPos(DungeonResponse res) {
//         return TestUtils.getEntities(res, "player").get(0).getPosition();
//     }

// }
