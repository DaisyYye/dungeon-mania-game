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
