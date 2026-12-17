package soulchasm.main.objects.jars;

import soulchasm.SoulChasm;

import java.awt.*;

public class WispJarObject extends GlowingJarObject {
    public WispJarObject() {
        super(new Color(102, 199, 255, 194), 240.0F, "objects/wispjarobject", "wispjar", () -> SoulChasm.particleWispSection);
    }
}
