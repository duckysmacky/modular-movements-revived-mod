package io.github.duckysmacky.modularmovementsrevived.compat;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Loader;

/**
 * Support for mods built on Vic's weaponlib (Modern Warfare 2.0, 3.0 and Modern Warfare Cubed)
 */
public class WeaponlibCompat {

    private static final String[] WEAPON_CLASSES = {
            "com.vicmatskiv.weaponlib.Weapon",
            "com.paneedah.weaponlib.Weapon"
    };

    private static Boolean loaded;
    private static List<Class<?>> weaponClasses;

    public static boolean isLoaded() {
        if (loaded == null) {
            loaded = Loader.isModLoaded("mw") || Loader.isModLoaded("mwc");
        }
        return loaded;
    }

    public static boolean isWeapon(ItemStack stack) {
        if (!isLoaded() || stack == null || stack.isEmpty()) {
            return false;
        }

        if (weaponClasses == null) {
            weaponClasses = new ArrayList<>();
            for (String name : WEAPON_CLASSES) {
                try {
                    weaponClasses.add(Class.forName(name, false, WeaponlibCompat.class.getClassLoader()));
                } catch (ClassNotFoundException ignored) {
                }
            }
        }

        for (Class<?> weaponClass : weaponClasses) {
            if (weaponClass.isInstance(stack.getItem())) {
                return true;
            }
        }
        return false;
    }
}
