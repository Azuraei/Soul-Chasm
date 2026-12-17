package soulchasm.main.objects.jars;

import soulchasm.SoulChasm;

import java.awt.*;

public class FireFlyJarObject extends GlowingJarObject {
    public FireFlyJarObject() {
        super(new Color(255, 251, 148, 249), 80.0F, "objects/fireflyjarobject", "fireflyjar", () -> SoulChasm.particleFireflySection);
    }
}
