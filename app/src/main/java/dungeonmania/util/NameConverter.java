package dungeonmania.util;

import java.util.Arrays;
import java.util.Iterator;

import dungeonmania.entities.Door;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LightBulb;
import dungeonmania.entities.Portal;
import dungeonmania.entities.SwitchDoor;

public class NameConverter {
    public static String toSnakeCase(Entity entity) {
        String nameBasic = toSnakeCase(entity.getClass().getSimpleName());
        System.err.println("ooo");
        if (entity instanceof Portal) {
            String color = "_" + ((Portal) entity).getColor().toLowerCase();
            return nameBasic + color;
        }
        if (entity instanceof Door) {
            String open = ((Door) entity).isOpen() ? "_open" : "";
            return nameBasic + open;
        }

        // also for switch doors?? unsure
        if (entity instanceof SwitchDoor) {
            String open = ((SwitchDoor) entity).isActivated() ? "_open" : "";
            return nameBasic + open;
        }

        // to represent light_bulb_off and light_bulb_on
        if (entity instanceof LightBulb) {
            System.err.println("dfs");
            System.err.println("jere");

            String on = ((LightBulb) entity).isActivated() ? "_on" : "_off";
            return nameBasic + on;
        }
        return nameBasic;
    }

    public static String toSnakeCase(String name) {
        String[] words = name.split("(?=[A-Z])");
        if (words.length == 1)
            return words[0].toLowerCase();

        StringBuilder builder = new StringBuilder();
        Iterator<String> iter = Arrays.stream(words).iterator();
        builder.append(iter.next().toLowerCase());

        while (iter.hasNext())
            builder.append("_").append(iter.next().toLowerCase());

        return builder.toString();
    }

    public static String toSnakeCase(Class<?> clazz) {
        return toSnakeCase(clazz.getSimpleName());
    }
}
