package soulchasm.main.items.trinkets.sealtrinkets;

import necesse.engine.localization.Localization;
import necesse.engine.util.GameBlackboard;
import necesse.entity.mobs.PlayerMob;
import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import necesse.gfx.gameTooltips.ListGameTooltips;
import necesse.inventory.InventoryItem;
import necesse.inventory.item.trinketItem.TrinketItem;
import necesse.inventory.lootTable.presets.IncursionTrinketsLootTable;
import soulchasm.SoulChasm;

import java.util.Collections;

public abstract class SoulSealBaseTrinket extends TrinketItem {
    protected static final String[] FRAGMENT_DISABLED_BY = {
            SoulChasm.SUMMON_SOUL_SEAL_ID,
            SoulChasm.MAGIC_SOUL_SEAL_ID,
            SoulChasm.RANGE_SOUL_SEAL_ID,
            SoulChasm.MELEE_SOUL_SEAL_ID,
            SoulChasm.SOUL_SEAL_ID,
            SoulChasm.BALANCED_SEAL_ID
    };

    protected static final String[] SEAL_DISABLED_BY = {
            SoulChasm.SOUL_SEAL_ID,
            SoulChasm.BALANCED_SEAL_ID
    };

    private final TrinketBuff[] buffs;
    private final String[] tooltipKeys;

    protected SoulSealBaseTrinket(Rarity rarity, int enchantCost, String[] disabledByIDs, TrinketBuff[] buffs, String... tooltipKeys) {
        super(rarity, enchantCost, IncursionTrinketsLootTable.incursionTrinkets);
        Collections.addAll(this.disabledBy, disabledByIDs);
        this.buffs = buffs;
        this.tooltipKeys = tooltipKeys;
    }

    @Override
    public TrinketBuff[] getBuffs(InventoryItem item) {
        return this.buffs;
    }

    @Override
    public ListGameTooltips getPreEnchantmentTooltips(InventoryItem item, PlayerMob perspective, GameBlackboard blackboard) {
        ListGameTooltips tooltips = super.getPreEnchantmentTooltips(item, perspective, blackboard);
        for (String key : this.tooltipKeys) {
            tooltips.add(Localization.translate("itemtooltip", key));
        }
        return tooltips;
    }
}
