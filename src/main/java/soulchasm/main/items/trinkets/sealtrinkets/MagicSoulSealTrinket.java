package soulchasm.main.items.trinkets.sealtrinkets;

import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.TrinketBuff;
import soulchasm.SoulChasm;

public class MagicSoulSealTrinket extends SoulSealBaseTrinket {
    public MagicSoulSealTrinket() {
        super(Rarity.EPIC, 1000, FRAGMENT_DISABLED_BY, new TrinketBuff[]{SoulChasm.MAGIC_SOUL_SEAL_BUFF}, "soulsealfragment", "soulsealfragment2");
    }
}
