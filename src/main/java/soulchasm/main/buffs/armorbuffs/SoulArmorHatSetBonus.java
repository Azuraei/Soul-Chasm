package soulchasm.main.buffs.armorbuffs;

import necesse.entity.mobs.buffs.ActiveBuff;
import necesse.entity.mobs.buffs.BuffEventSubscriber;
import necesse.entity.mobs.buffs.BuffModifiers;
import necesse.inventory.item.upgradeUtils.FloatUpgradeValue;

public class SoulArmorHatSetBonus extends SoulArmorSetBonus {
    public FloatUpgradeValue maxMana = (new FloatUpgradeValue(0, 0.15F)).setBaseValue(1.75F).setUpgradedValue(1.0F, 1.75F);

    @Override
    public void init(ActiveBuff buff, BuffEventSubscriber eventSubscriber) {
        super.init(buff, eventSubscriber);
        buff.setModifier(BuffModifiers.MAX_MANA, this.maxMana.getValue(buff.getUpgradeTier()));
        buff.setModifier(BuffModifiers.MANA_USAGE, -0.2F);
    }
}
