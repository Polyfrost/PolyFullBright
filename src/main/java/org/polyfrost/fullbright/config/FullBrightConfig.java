package org.polyfrost.fullbright.config;

import org.polyfrost.fullbright.FullBright;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Keybind;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.ui.v1.keybind.KeybindHelper;
import org.polyfrost.oneconfig.api.ui.v1.keybind.OneConfigKeybind;

public class FullBrightConfig extends Config {
    public FullBrightConfig() {
        super(FullBright.ID + ".json", FullBright.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    @Switch(
            title = "Enable FullBright"
    )
    public boolean enable = true;

    @Keybind(
            title = "Toggle FullBright",
            description = "Turns FullBright on or off."
    )
    public OneConfigKeybind toggleKey = KeybindHelper.builder().action((Runnable) this::toggle).build();

    @Slider(
            title = "Light Level",
            description = "The light level everything is rendered at. Server-side logic such as mob spawning is unaffected.",
            max = 15f, step = 1f
    )
    public int lightLevel = 15;

    private void toggle() {
        getProperty("enable").setAs(!enable);
        save();
    }
}
