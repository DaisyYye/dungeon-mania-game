package dungeonmania.mvp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import dungeonmania.DungeonManiaController;
import dungeonmania.response.models.DungeonResponse;
import dungeonmania.util.Direction;
import dungeonmania.util.Position;

public class LogicEntitiesTest {
    @Test
    @Tag("20-1")
    @DisplayName("Test basic logic of current can be conducted through wires and activated switches")
    public void conductCurrentBasic() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_conductCurrentBasic",
                "c_LogicSwitchesTest_conductCurrentBasic");

        assertTrue(boulderAt(res, 1, 0));
        assertEquals(0, TestUtils.getInventory(res, "light_bulb_off").size());

        // Player moves boulder to activate switch
        res = dmc.tick(Direction.RIGHT);
        assertTrue(boulderAt(res, 2, 0));
        assertEquals(new Position(1, 0), getPlayerPos(res));

        // light bulb is on
        assertEquals(1, TestUtils.getInventory(res, "light_bulb_on").size());

        // Player moves boulder off the switch
        res = dmc.tick(Direction.RIGHT);

        // light bulb is off
        assertEquals(1, TestUtils.getInventory(res, "light_bulb_off").size());
    }

    @Test
    @Tag("20-2")
    @DisplayName("Test Switches and wires are not logical entities but conductors")
    public void switchesAndWiresAreConductors() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_switchesAndWiresAreConductors",
                "c_LogicSwitchesTest_switchesAndWiresAreConductors");

        // activate cardinally adjacent wires and logical entities when they are switched on or conducting.

    }

    @Test
    @Tag("20-3")
    @DisplayName("Test Light bulbs and switch doors can be activated but do not transmit current")
    public void lightBulbAndSDoorsNotPassCurrent() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_lightBulbAndSDoorsNotPassCurrent",
                "c_LogicSwitchesTest_lightBulbAndSDoorsNotPassCurrent");
        // Light bulbs and switch doors can be activated but do not transmit current through themselves.

    }

    @Test
    @Tag("20-4")
    @DisplayName("Test Wires and logical entities will remain activated as long as there is a current")
    public void remainActivitaedWithCurrent() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_remainActivitaedWithCurrent",
                "c_LogicSwitchesTest_remainActivitaedWithCurrent");
        // All switches will be created in inactive state as well as all the logical entities.
        // Wires and logical entities will also remain activated as long as there is a current
        // from a switch running through them

    }

    @Test
    @Tag("20-5")
    @DisplayName("Test multiple switches powering a component, it will remain activated as long as there is a current")
    public void multipleSwitchesRemainActivitaed() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_multipleSwitchesRemainActivitaed",
                "c_LogicSwitchesTest_multipleSwitchesRemainActivitaed");
        // if at some point there were multiple switches powering a component and one of them is turned off,
        // the component will remain activated if there is still current that can reach it.
    }

    @Test
    @Tag("20-6")
    @DisplayName("Test multiple switches powering a component, it will remain activated as long as there is a current")
    public void sourcePowerDestroyed() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_multipleSwitchesRemainActivitaed",
                "c_LogicSwitchesTest_multipleSwitchesRemainActivitaed");
        // If the source of power for a logical component has been switched off or destroyed,
        //  then the logical component will be deactivated.
    }

    @Test
    @Tag("20-7")
    @DisplayName("Test multiple switches powering a component, it will remain activated as long as there is a current")
    public void nonLogicEntitiesDontInteract() {
        DungeonManiaController dmc;
        dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_LogicSwitchesTest_multipleSwitchesRemainActivitaed",
                "c_LogicSwitchesTest_multipleSwitchesRemainActivitaed");
        // Any other entities do not have conductive or logical behaviours
        //  when placed next to a conducting wire or switch.
    }

    private Position getPlayerPos(DungeonResponse res) {
        return TestUtils.getEntities(res, "player").get(0).getPosition();
    }

    private boolean boulderAt(DungeonResponse res, int x, int y) {
        Position pos = new Position(x, y);
        return TestUtils.getEntitiesStream(res, "boulder").anyMatch(it -> it.getPosition().equals(pos));
    }

}
