package soulchasm.main.items.trinkets.sealtrinkets;

import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import soulchasm.SoulChasm;

public class SoulSealTrinket extends SoulSealBaseTrinket {
    public SoulSealTrinket() {
        super(
                Rarity.LEGENDARY,
                1200,
                SEAL_DISABLED_BY,
                new TrinketBuff[]{
                        SoulChasm.MELEE_SOUL_SEAL_BUFF,
                        SoulChasm.SUMMON_SOUL_SEAL_BUFF,
                        SoulChasm.MAGIC_SOUL_SEAL_BUFF,
                        SoulChasm.RANGE_SOUL_SEAL_BUFF
                },
                "soulsealfull",
                "soulsealfragment2",
                "soulsealsummonfragment"
        );
    }
}
