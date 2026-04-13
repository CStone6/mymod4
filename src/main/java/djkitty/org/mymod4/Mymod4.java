package djkitty.org.mymod4;


import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static net.minecraft.server.command.CommandManager.literal;

public class Mymod4 implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("djkitty_mymod4");

    public static final SoundEvent BOMB_SOUND = Registry.register(
            Registries.SOUND_EVENT,
            Identifier.of("djkitty_mymod4", "bomb"),
            SoundEvent.of(Identifier.of("djkitty_mymod4", "bomb"))
    );
    public static final Ligma LIGMA = new Ligma(new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of("djkitty_mymod4", "ligma")))
            .equippable(EquipmentSlot.CHEST)
            .rarity(Rarity.EPIC)
            .fireproof()
            .maxCount(128)
    );

    @Override
    public void onInitialize() {
        LOGGER.info("logger works");

        Registry.register(Registries.ITEM,
                Identifier.of("djkitty_mymod4", "ligma"), LIGMA);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(content -> {
                    content.add(LIGMA);
                });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    literal("hello").executes(context -> {
                        context.getSource().sendMessage(
                                Text.literal("world").formatted(Formatting.AQUA)
                        );
                        return 1;
                    })
            );
        });
    }
}
