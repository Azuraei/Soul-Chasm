package soulchasm.main.items.tools;

import necesse.engine.localization.Localization;
import necesse.engine.network.gameNetworkData.GNDItemMap;
import necesse.engine.util.GameBlackboard;
import necesse.engine.util.GameMath;
import necesse.engine.util.GameRandom;
import necesse.entity.mobs.GameDamage;
import necesse.entity.mobs.PlayerMob;
import necesse.entity.mobs.buffs.ActiveBuff;
import necesse.entity.mobs.itemAttacker.ItemAttackSlot;
import necesse.entity.mobs.itemAttacker.ItemAttackerMob;
import necesse.entity.projectile.Projectile;
import necesse.gfx.gameTooltips.ListGameTooltips;
import necesse.inventory.InventoryItem;
import necesse.inventory.item.ItemInteractAction;
import necesse.inventory.item.arrowItem.ArrowItem;
import necesse.inventory.item.toolItem.projectileToolItem.bowProjectileToolItem.BowProjectileToolItem;
import necesse.inventory.lootTable.presets.IncursionBowWeaponsLootTable;
import necesse.level.maps.Level;
import soulchasm.SoulChasm;
import soulchasm.main.projectiles.sealprojectiles.SoulArrowProjectile;

import java.awt.geom.Point2D;

public class PhantasmBow extends BowProjectileToolItem implements ItemInteractAction {
    public PhantasmBow() {
        super(1400, IncursionBowWeaponsLootTable.incursionBowWeapons);
        this.rarity = Rarity.EPIC;
        this.attackAnimTime.setBaseValue(250);
        this.attackDamage.setBaseValue(50.0F).setUpgradedValue(1.0F, 50.0F);
        this.attackRange.setBaseValue(600);
        this.velocity.setBaseValue(250).setUpgradedValue(1.0F, 250);
        this.attackXOffset = 12;
        this.attackYOffset = 28;
        this.canBeUsedForRaids = false;
    }

    public boolean canLevelInteract(Level level, int x, int y, ItemAttackerMob attackerMob, InventoryItem item) {
        boolean hasBuffs = attackerMob.buffManager.hasBuff(SoulChasm.SOUL_BOW_BUFF.getID()) || attackerMob.buffManager.hasBuff(SoulChasm.SOUL_BOW_COOLDOWN_BUFF.getID());
        return !hasBuffs;
    }

    public InventoryItem onLevelInteract(Level level, int x, int y, ItemAttackerMob attackerMob, int attackHeight, InventoryItem item, ItemAttackSlot slot, int seed, GNDItemMap mapContent) {
        float duration = 5;
        attackerMob.buffManager.addBuff(new ActiveBuff(SoulChasm.SOUL_BOW_BUFF, attackerMob, duration, null), false);
        attackerMob.buffManager.addBuff(new ActiveBuff(SoulChasm.SOUL_BOW_COOLDOWN_BUFF, attackerMob, duration*4, null), false);
        return item;
    }

    public float getItemCooldownPercent(InventoryItem item, PlayerMob perspective) {
        return perspective.buffManager.getBuffDurationLeftSeconds(SoulChasm.SOUL_BOW_COOLDOWN_BUFF) / 8.0F;
    }
    @Override
    public Projectile getProjectile(Level level, int x, int y, ItemAttackerMob attackerMob, InventoryItem item, int seed, ArrowItem arrow, boolean consumeAmmo, GNDItemMap mapContent) {
        boolean altFire = attackerMob.buffManager.hasBuff(SoulChasm.SOUL_BOW_BUFF.getID());
        float velocity = arrow.modVelocity((float)this.getProjectileVelocity(item, attackerMob));
        int range = arrow.modRange(this.getAttackRange(item));
        GameDamage damage = arrow.modDamage(this.getAttackDamage(item));
        int knockback = arrow.modKnockback(this.getKnockback(item, attackerMob));
        float resilienceGain = this.getResilienceGain(item);
        if (altFire) {
            GameRandom random = GameRandom.globalRandom;
            int randomPosX = GameRandom.getIntBetween(random, -10, 10);
            int randomPosY = GameRandom.getIntBetween(random, -10, 10);
            Point2D.Float dir = GameMath.normalize(attackerMob.x - (float)x, attackerMob.y - (float)y);
            int offsetDistance = random.getIntBetween(0, 15);
            Point2D.Float offset = new Point2D.Float(-dir.x * (float)offsetDistance, -dir.y * (float)offsetDistance);
            offset = GameMath.getPerpendicularPoint(offset, (float)random.getIntBetween(-20, 20), dir);
            return new SoulArrowProjectile(level, attackerMob, attackerMob.x + offset.x, attackerMob.y + offset.y, (float) x + randomPosX, (float) y + randomPosY, velocity, range, damage, knockback);
        }  else {
            return this.getProjectile(level, x, y, attackerMob, item, seed, arrow, consumeAmmo, velocity, range, damage, knockback, resilienceGain, mapContent);
        }
    }

    public ListGameTooltips getPreEnchantmentTooltips(InventoryItem item, PlayerMob perspective, GameBlackboard blackboard) {
        ListGameTooltips tooltips = super.getPreEnchantmentTooltips(item, perspective, blackboard);
        tooltips.add(Localization.translate("itemtooltip", "soulmetalbowtip"),400);
        return tooltips;
    }
}
