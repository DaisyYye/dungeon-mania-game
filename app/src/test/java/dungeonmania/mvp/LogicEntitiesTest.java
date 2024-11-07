// package dungeonmania.mvp;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertNotEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;

// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Tag;
// import org.junit.jupiter.api.Test;

// import dungeonmania.DungeonManiaController;
// import dungeonmania.response.models.DungeonResponse;
// import dungeonmania.util.Direction;
// import dungeonmania.util.Position;

// public class LogicEntitiesTest {
//     @Test
//     @Tag("20-1")
//     @DisplayName("Test basic logic of current can be conducted through wires and activated switches")
//     public void conductCurrentBasic() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_conductCurrentBasic",
//                 "c_LogicSwitchesTest_conductCurrentBasic");

//         assertTrue(boulderAt(res, 1, 0));
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate switch
//         res = dmc.tick(Direction.RIGHT);
//         assertTrue(boulderAt(res, 2, 0));
//         assertEquals(new Position(1, 0), getPlayerPos(res));

//         // light bulb is on
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());

//         // Player moves boulder off the switch
//         res = dmc.tick(Direction.RIGHT);

//         // light bulb is off
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());
//     }

//     @Test
//     @Tag("20-3")
//     @DisplayName("Test Light bulbs can be activated but do not transmit current")
//     public void lightBulbNotPassCurrent() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_lightBulbNotPassCurrent",
//                 "c_LogicSwitchesTest_lightBulbNotPassCurrent");

//         assertTrue(boulderAt(res, 1, 0));
//         assertEquals(2, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate switch
//         res = dmc.tick(Direction.RIGHT);
//         assertTrue(boulderAt(res, 2, 0));
//         assertEquals(new Position(1, 0), getPlayerPos(res));

//         // one light bulb is on, the one next to it remains off
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//     }

//     @Test
//     @Tag("20-3")
//     @DisplayName("Test switch doors can be activated but do not transmit current")
//     public void switchDoorsNotPassCurrent() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_switchDoorsNotPassCurrent",
//                 "c_LogicSwitchesTest_switchDoorsNotPassCurrent");
//         assertTrue(boulderAt(res, 1, 0));
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate switch
//         res = dmc.tick(Direction.RIGHT);
//         assertTrue(boulderAt(res, 2, 0));
//         assertEquals(new Position(1, 0), getPlayerPos(res));

//         // light bulb remains off
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//     }

//     @Test
//     @Tag("20-4")
//     @DisplayName("Test multiple switches powering a component - remain activated as long as there is a current")
//     public void multipleSwitchesRemainActivitaed() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_remainActivitaedWithCurrent",
//                 "c_LogicSwitchesTest_remainActivitaedWithCurrent");

//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());

//         // Player moves boulder to activate switch
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());

//         // Player moves the 2nd boulder to active another switch
//         assertEquals(new Position(1, 1), getPlayerPos(res));
//         res = dmc.tick(Direction.LEFT);
//         res = dmc.tick(Direction.UP);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(1, 0), getPlayerPos(res));

//         // Player moves the 1st boulder away from switch to deactivate it
//         res = dmc.tick(Direction.DOWN);
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(new Position(2, 1), getPlayerPos(res));

//         // light bulb remains on
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());

//     }

//     @Test
//     @Tag("20-6")
//     @DisplayName("Test spiders can just able to walk over Switch Doors like normal Doors. ")
//     public void spiderWalkThroughSwitchDoor() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_spiderWalkThroughSwitchDoor",
//                 "c_LogicSwitchesTest_spiderWalkThroughSwitchDoor");
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());
//         assertEquals(new Position(0, 1), getSpiderPos(res));

//         // Player moves
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size()); // Switch door not activated

//         // Spider passes the off switch door
//         assertNotEquals(new Position(0, 1), getSpiderPos(res));

//     }

//     @Test
//     @Tag("0-7")
//     @DisplayName("Test Dryrun for logic switches")
//     public void dryrunLogic() {
//         DungeonManiaController dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_dryrun", "c_LogicSwitchesTest_dryrun");
//         assertTrue(TestUtils.countType(res, "switch_door") == 1);
//         assertTrue(TestUtils.countType(res, "bomb") == 1);
//         assertTrue(TestUtils.countType(res, "wire") == 1);
//         assertTrue(TestUtils.countType(res, "light_bulb_off") >= 1);
//         res = dmc.tick(Direction.RIGHT);
//         assertTrue(TestUtils.countType(res, "light_bulb_on") == 1);
//     }

//     private Position getPlayerPos(DungeonResponse res) {
//         return TestUtils.getEntities(res, "player").get(0).getPosition();
//     }

//     private Position getSpiderPos(DungeonResponse res) {
//         return TestUtils.getEntities(res, "spider").get(0).getPosition();
//     }

//     private boolean boulderAt(DungeonResponse res, int x, int y) {
//         Position pos = new Position(x, y);
//         return TestUtils.getEntitiesStream(res, "boulder").anyMatch(it -> it.getPosition().equals(pos));
//     }

// }
