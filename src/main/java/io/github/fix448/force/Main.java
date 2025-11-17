package io.github.fix448.force;

import io.github.fix448.force.item.ItemManager;
import net.fabricmc.api.ModInitializer;

public class Main implements ModInitializer {

    public static final String MOD_ID = "force";

    @Override
    public void onInitialize() {
        ItemManager.initialise();
    }
}
