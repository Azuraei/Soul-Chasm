package soulchasm.main.items.trinkets.sealtrinkets;

import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import soulchasm.SoulChasm;

public class BalancedSealTrinket extends SoulSealBaseTrinket {
    public BalancedSealTrinket() {
        super(
                Rarity.LEGENDARY,
                1200,
                SEAL_DISABLED_BY,
                new TrinketBuff[]{
                        SoulChasm.BALANCED_SEAL_BUFF,
                        SoulChasm.MELEE_SOUL_SEAL_BUFF,
                        SoulChasm.SUMMON_SOUL_SEAL_BUFF,
                        SoulChasm.MAGIC_SOUL_SEAL_BUFF,
                        SoulChasm.RANGE_SOUL_SEAL_BUFF
                },
                "soulsealbalanced",
                "soulsealfragment2",
                "soulsealsummonfragment",
                "soulsealbalanced2"
        );
        this.disabledBy.add("balancedfrostfirefoci");
        this.disabledBy.add("balancedfoci");
    }
}
