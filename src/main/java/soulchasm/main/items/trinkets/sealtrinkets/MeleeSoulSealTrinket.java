package soulchasm.main.items.trinkets.sealtrinkets;

import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import soulchasm.SoulChasm;

public class MeleeSoulSealTrinket extends SoulSealBaseTrinket {
    public MeleeSoulSealTrinket() {
        super(Rarity.EPIC, 1000, FRAGMENT_DISABLED_BY, new TrinketBuff[]{SoulChasm.MELEE_SOUL_SEAL_BUFF}, "soulsealfragment", "soulsealfragment2");
    }
}
