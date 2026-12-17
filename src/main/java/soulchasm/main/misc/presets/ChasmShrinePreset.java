package soulchasm.main.misc.presets;

import necesse.engine.util.GameRandom;
import necesse.level.maps.presets.Preset;
import soulchasm.SoulChasm;

import java.awt.*;

public class ChasmShrinePreset extends Preset {
    public ChasmShrinePreset(int size, GameRandom random) {

        super(size, size);
        int mid = this.width / 2;
        int maxDistance = size / 2 * 32;
        int floor1 = SoulChasm.chasmBrickFloorTileID;
        int floor2 = SoulChasm.chasmFloorTileID;
        int monument = SoulChasm.chasmMonumentObjectID;

        Point point = new Point(size/2, size/2);
        for(int x = 0; x < this.width; ++x) {
            for (int y = 0; y < this.height; ++y) {
                float distance = (float) (new Point(mid * 32 + 16, mid * 32 + 16)).distance(x * 32 + 16, y * 32 + 16);
                float distancePerc = distance / (float) maxDistance;
                if (distancePerc < 0.7F) {
                    this.setTile(x, y, random.getChance(0.7F) ? floor1 : floor2);
                    this.setObject(x, y, 0);
                } else if (distancePerc <= 1.0F) {
                    float chance = Math.abs((distancePerc - 0.5F) * 2.0F - 1.0F) * 2.0F;
                    if (random.getChance(chance)) {
                        this.setTile(x, y, random.getChance(0.5F) ? floor1 : floor2);
                        this.setObject(x, y, 0);
                    }
                }
            }
        }
        this.setObject(point.x, point.y, monument);
        this.addInventory(SoulChasm.chasmShrineLootTable, random, point.x, point.y, monument);
        this.setObject(point.x+4, point.y, SoulChasm.chasmStatueObjectID, 3);
        this.setObject(point.x-4, point.y, SoulChasm.chasmStatueObjectID, 1);
        this.setObject(point.x, point.y+4, SoulChasm.chasmStatueObjectID, 0);
        this.setObject(point.x, point.y-4, SoulChasm.chasmStatueObjectID, 2);
    }
}