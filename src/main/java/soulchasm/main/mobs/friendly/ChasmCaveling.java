package soulchasm.main.mobs.friendly;

import necesse.engine.util.GameRandom;
import necesse.entity.mobs.friendly.critters.caveling.CavelingMob;
import necesse.inventory.InventoryItem;
import necesse.inventory.lootTable.LootTable;
import necesse.inventory.lootTable.lootItem.LootItem;
import soulchasm.SoulChasm;

public class ChasmCaveling extends CavelingMob {
    public ChasmCaveling() {
        super(500, 50);
    }

    public void init() {
        super.init();
        this.texture = SoulChasm.chasmCaveling;
        this.popParticleColor = SoulChasm.chasmStoneLightMapColor;
        this.singleRockSmallStringID = "chasmrocksmall";
        if (this.item == null) {
            this.item = GameRandom.globalRandom.getOneOf(new InventoryItem(SoulChasm.CRYSTALIZED_SOUL_ORE_ITEM_ID, GameRandom.globalRandom.getIntBetween(8, 12)));
        }
    }

    @Override
    public LootTable getLootTable() {
        return super.getLootTable();
    }

    @Override
    public LootTable getCavelingDropsAsLootTable() {
        return new LootTable(new LootItem(SoulChasm.CRYSTALIZED_SOUL_ORE_ITEM_ID, 1));
    }
}