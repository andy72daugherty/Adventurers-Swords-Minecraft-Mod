package net.moltencore.adventurersswords.item;

import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.moltencore.adventurersswords.AdventurersSwords;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AdventurersSwords.MOD_ID);

    public static final RegistryObject<Item> ADVENTURERSSWORD = ITEMS.register("adventurerssword",
            () -> new SwordItem(Tiers.GOLD, 4, -2.4f, new Item.Properties().rarity(Rarity.UNCOMMON).durability(1561)));
    public static final RegistryObject<Item> ROOTEDSWORD = ITEMS.register("rootedsword",
            () -> new SwordItem(Tiers.IRON, 3, -2.4f, new Item.Properties().durability(1561)));
    public static final RegistryObject<Item> BLOODSWORD = ITEMS.register("bloodsword",
            () -> new SwordItem(Tiers.IRON, 4, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> GRASSBLADE = ITEMS.register("grassblade",
            () -> new SwordItem(Tiers.IRON, 3, -2.4f, new Item.Properties()) {
                @Override
                public boolean isDamageable(ItemStack stack) {
                    return false;
                }

                @Override
                public void setDamage(ItemStack stack, int damage) {
                    // Do nothing so durability never changes
                }

                @Override
                public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
                    pTooltipComponents.add(Component.translatable("item.unbreakable").withStyle(ChatFormatting.BLUE));
                    super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
                }
            });

    public static final RegistryObject<Item> STEVESWORD = ITEMS.register("stevesword",
            () -> new SwordItem(Tiers.IRON, 4, -2.4f, new Item.Properties().rarity(Rarity.RARE).durability(1600)));
    public static final RegistryObject<Item> MAGICSWORD = ITEMS.register("magicsword",
            () -> new SwordItem(Tiers.NETHERITE, 4, -2.4f, new Item.Properties().rarity(Rarity.EPIC)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
