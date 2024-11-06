// package dungeonmania.mvp;

// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Tag;
// import org.junit.jupiter.api.Test;

// import dungeonmania.DungeonManiaController;
// import dungeonmania.response.models.DungeonResponse;
// import dungeonmania.util.Direction;
// import dungeonmania.util.Position;

// public class LogicSwitchesEntitiesTest {
//     @Test
//     @Tag("19-1")
//     @DisplayName("Test Light bulbs cannot be collected and is created as turned off")
//     public void cannotcollectLightbulbs() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesEntitiesTest_cannotcollectLightbulbs",
//                 "c_LogicSwitchesEntitiesTest_cannotcollectLightbulbs");

//         // try to collect light bulb
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(0, TestUtils.getInventory(res, "light_bulb_off").size());
//     }

//     @Test
//     @Tag("19-2")
//     @DisplayName("Test switch doors cannot be opened by key")
//     public void cannotOpenWithKeySwitchDoors() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesEntitiesTest_cannotOpenWithKeySwitchDoors",
//                 "c_LogicSwitchesEntitiesTest_cannotOpenWithKeySwitchDoors");
//         Position pos = TestUtils.getEntities(res, "player").get(0).getPosition();

//         // pick up key
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(1, TestUtils.getInventory(res, "key").size());
//         pos = TestUtils.getEntities(res, "player").get(0).getPosition();

//         // try to walk through switch door and fail
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(pos, TestUtils.getEntities(res, "player").get(0).getPosition());
//     }

//     @Test
//     @Tag("19-3")
//     @DisplayName("Test wires cannot be collected and can be walked on")
//     public void cannotcollectWire() {
//         DungeonManiaController dmc;
//         dmc = new DungeonManiaController();
//         DungeonResponse res = dmc.newGame("d_LogicSwitchesEntitiesTest_cannotcollectWire",
//                 "c_LogicSwitchesEntitiesTest_cannotcollectWire");

//         // Initial positon
//         assertEquals(new Position(0, 0), getPlayerPos(res));
//         assertEquals(new Position(1, 0), getWirePos(res));

//         // try to collect wire
//         res = dmc.tick(Direction.RIGHT);
//         assertEquals(0, TestUtils.getInventory(res, "wire").size());
//         // stepping on the wire
//         assertEquals(new Position(1, 0), getPlayerPos(res));
//         assertEquals(new Position(1, 0), getWirePos(res));
//     }

//     private Position getPlayerPos(DungeonResponse res) {
//         return TestUtils.getEntities(res, "player").get(0).getPosition();
//     }

//     private Position getWirePos(DungeonResponse res) {
//         return TestUtils.getEntities(res, "wire").get(0).getPosition();
//     }

// }
