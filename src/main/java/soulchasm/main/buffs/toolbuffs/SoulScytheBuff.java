package soulchasm.main.buffs.toolbuffs;

import necesse.entity.mobs.Mob;
import necesse.entity.mobs.MobWasHitEvent;
import necesse.entity.mobs.buffs.ActiveBuff;
import necesse.entity.mobs.buffs.BuffEventSubscriber;
import necesse.entity.mobs.buffs.staticBuffs.Buff;
import soulchasm.SoulChasm;

public class SoulScytheBuff extends Buff {
    public SoulScytheBuff() {
        this.isVisible = false;
    }

    public void init(ActiveBuff buff, BuffEventSubscriber eventSubscriber) {}

    public void onHasAttacked(ActiveBuff buff, MobWasHitEvent event) {
        super.onHasAttacked(buff, event);
        Mob target = event.target;
        target.buffManager.addBuff(new ActiveBuff(SoulChasm.SOUL_BLEED_STACK_BUFF, buff.owner, 8.0F, buff.owner), true);
    }
}