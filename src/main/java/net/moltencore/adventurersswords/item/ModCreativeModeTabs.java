package net.moltencore.adventurersswords.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.moltencore.adventurersswords.AdventurersSwords;
import net.minecraft.world.item.CreativeModeTab;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AdventurersSwords.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SWORD_TAB = CREATIVE_MODE_TABS.register("sword_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ADVENTURERSSWORD.get()))
                    .title(Component.translatable("creativetab.sword_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.ADVENTURERSSWORD.get());
                        pOutput.accept(ModItems.ROOTEDSWORD.get());
                        pOutput.accept(ModItems.BLOODSWORD.get());
                        pOutput.accept(ModItems.GRASSBLADE.get());
                        pOutput.accept(ModItems.STEVESWORD.get());
                        pOutput.accept(ModItems.MAGICSWORD.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
