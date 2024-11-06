package dungeonmania.mvp;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import dungeonmania.DungeonManiaController;
import dungeonmania.exceptions.InvalidActionException;
import dungeonmania.response.models.BattleResponse;
import dungeonmania.response.models.DungeonResponse;
import dungeonmania.response.models.RoundResponse;
import dungeonmania.util.Direction;
import dungeonmania.util.Position;

public class MidnightArmourTest {
    @Test
    @Tag("18-1")
    @DisplayName("Test Midnight armour cannot be built with zombies")
    public void trybuildMidnightArmourwithZombies() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_dMidnightArmourTest_cannotbuild", "c_dMidnightArmourTest_cannotbuild");
        // Pick up Sword
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sword").size());

        // Pick up Sun Stone
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());

        // Attempt to build Midnight Armour
        assertThrows(InvalidActionException.class, () -> dmc.build("midnight_armour"));

        // Confirm that Midnight Armour was not added to the inventory
        assertEquals(0, TestUtils.getInventory(res, "midnight_armour").size());

    }

    @Test
    @Tag("18-2")
    @DisplayName("Test Midnight armour can be built")
    public void buildMidnightArmour() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_dMidnightArmourTest_canbuild", "c_dMidnightArmourTest_canbuild");
        String config = "c_dMidnightArmourTest_canbuild";
        // crafted with (1 sword + 1 sun stone) if there are no zombies currently in the dungeon.
        // Pick up Sword
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sword").size());

        // Pick up Sun Stone
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());

        // Build Midnight Armour
        assertEquals(0, TestUtils.getInventory(res, "midnight_armour").size());
        res = assertDoesNotThrow(() -> dmc.build("midnight_armour"));
        assertEquals(1, TestUtils.getInventory(res, "midnight_armour").size());

        assertEquals(1, TestUtils.getInventory(res, "midnight_armour").size());

    }

    @Test
    @Tag("18-3")
    @DisplayName("Test Midnight armour gives buffer instanly once built")
    public void testMidnightArmourbuffer() {
        DungeonManiaController dmc = new DungeonManiaController();
        DungeonResponse res = dmc.newGame("d_MidnightArmourTest_buffer", "c_dMidnightArmourTest_buffer");
        String config = "c_dMidnightArmourTest_buffer";
        // Pick up Sword
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sword").size());

        // Pick up Sun Stone
        res = dmc.tick(Direction.RIGHT);
        assertEquals(1, TestUtils.getInventory(res, "sun_stone").size());

        // Build Midnight Armour
        assertEquals(0, TestUtils.getInventory(res, "midnight_armour").size());
        res = assertDoesNotThrow(() -> dmc.build("midnight_armour"));
        assertEquals(1, TestUtils.getInventory(res, "midnight_armour").size());

        // Battle the zombie
        res = dmc.tick(Direction.LEFT);
        assertEquals(new Position(1, 1), getPlayerPos(res));
        List<BattleResponse> battles = res.getBattles();
        BattleResponse battle = battles.get(0);

        double playerBaseAttack = Double.parseDouble(TestUtils.getValueFromConfigFile("player_attack", config));

        RoundResponse firstRound = battle.getRounds().get(0);

        assertEquals((playerBaseAttack + 5) / 5, -firstRound.getDeltaEnemyHealth(), 0.001);
    }

    private Position getPlayerPos(DungeonResponse res) {
        return TestUtils.getEntities(res, "player").get(0).getPosition();
    }

}
