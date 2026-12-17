package soulchasm.main.items.trinkets.sealtrinkets;

import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import soulchasm.SoulChasm;

public class SummonSoulSealTrinket extends SoulSealBaseTrinket {
    public SummonSoulSealTrinket() {
        super(Rarity.EPIC, 1000, FRAGMENT_DISABLED_BY, new TrinketBuff[]{SoulChasm.SUMMON_SOUL_SEAL_BUFF}, "soulsealfragment", "soulsealsummonfragment");
    }
}
