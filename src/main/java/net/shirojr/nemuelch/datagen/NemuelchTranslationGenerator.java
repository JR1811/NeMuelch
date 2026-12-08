package net.shirojr.nemuelch.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.shirojr.nemuelch.NeMuelch;
import net.shirojr.nemuelch.event.handler.KeyBindEvents;
import net.shirojr.nemuelch.init.*;
import net.shirojr.nemuelch.item.custom.block.CrateBlockItem;
import net.shirojr.nemuelch.item.custom.castAndMagicItem.MiasmaItem;
import net.shirojr.nemuelch.item.custom.supportItem.SmokingPipeItem;
import net.shirojr.nemuelch.misc.EntitySlowingFeature;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class NemuelchTranslationGenerator extends FabricLanguageProvider {
    public NemuelchTranslationGenerator(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generateTranslations(TranslationBuilder builder) {
        builder.add(NeMuelchEntities.POT_LAUNCHER, cleanString(Registries.ENTITY_TYPE.getId(NeMuelchEntities.POT_LAUNCHER), false));
        builder.add(NeMuelchEntities.DROP_POT, cleanString(Registries.ENTITY_TYPE.getId(NeMuelchEntities.DROP_POT), false));
        builder.add(NeMuelchEntities.SLIME_ITEM, "Slime");
        builder.add(NeMuelchEntities.ARKADUSCANE_PROJECTILE, cleanString(Registries.ENTITY_TYPE.getId(NeMuelchEntities.ARKADUSCANE_PROJECTILE), false));
        builder.add(NeMuelchEntities.DUMMY_CQC, "Dummy");
        builder.add("entity.nemuelch.dummy_cqc.set_group", "Set Entity Group: %s");
        builder.add("entity.nemuelch.dummy_cqc.attack_blocked", "Attack was blocked with a Shield");

        builder.add(NeMuelchItems.POT_LAUNCHER, cleanString(Registries.ITEM.getId(NeMuelchItems.POT_LAUNCHER), false));
        builder.add(NeMuelchItems.POT_LAUNCHER_LEGS, cleanString(Registries.ITEM.getId(NeMuelchItems.POT_LAUNCHER_LEGS), false));
        builder.add(NeMuelchItems.POT_LAUNCHER_DEEPSLATE_BASKET, cleanString(Registries.ITEM.getId(NeMuelchItems.POT_LAUNCHER_DEEPSLATE_BASKET), false));
        builder.add(NeMuelchItems.POT_LAUNCHER_LOADER, cleanString(Registries.ITEM.getId(NeMuelchItems.POT_LAUNCHER_LOADER), false));
        builder.add(NeMuelchItems.BOOK_WRAPPER, cleanString(Registries.ITEM.getId(NeMuelchItems.BOOK_WRAPPER), false));
        builder.add(NeMuelchItems.LARD, cleanString(Registries.ITEM.getId(NeMuelchItems.LARD), false));
        builder.add(NeMuelchItems.SOAP, cleanString(Registries.ITEM.getId(NeMuelchItems.SOAP), false));
        builder.add(NeMuelchItems.CREATIVE_SOAP, cleanString(Registries.ITEM.getId(NeMuelchItems.CREATIVE_SOAP), false));
        builder.add(NeMuelchItems.SOUND_TOOL, cleanString(Registries.ITEM.getId(NeMuelchItems.SOUND_TOOL), false));
        builder.add(NeMuelchItems.DISPLACEMENT_TOOL, "Camera Displacement Tool");
        builder.add(NeMuelchItems.ROPE_MODIFIER, "Rope Modification Tool");
        builder.add(NeMuelchItems.MEAT_LUMP, cleanString(Registries.ITEM.getId(NeMuelchItems.MEAT_LUMP), false));
        builder.add(NeMuelchItems.COOKED_MEAT_LUMP, cleanString(Registries.ITEM.getId(NeMuelchItems.COOKED_MEAT_LUMP), false));
        builder.add(NeMuelchItems.ROTTEN_MEAT_LUMP, cleanString(Registries.ITEM.getId(NeMuelchItems.ROTTEN_MEAT_LUMP), false));
        builder.add(NeMuelchItems.DUMMY, "Target Practice Dummy");
        builder.add(NeMuelchItems.SHIELD_BUCKLER, cleanString(Registries.ITEM.getId(NeMuelchItems.SHIELD_BUCKLER), true));
        builder.add(NeMuelchItems.COMB, cleanString(Registries.ITEM.getId(NeMuelchItems.COMB), false));
        for (CrateBlockItem crate : NeMuelchItems.CRATES) {
            builder.add(crate, cleanString(Registries.ITEM.getId(crate), false));
        }
        builder.add(NeMuelchItems.GLOVE, "Glove");
        builder.add(NeMuelchItems.CHAINED_MACE, cleanString(Registries.ITEM.getId(NeMuelchItems.CHAINED_MACE), false));
        NeMuelchItems.CLIMBING_PICKAXES.forEach(item ->
                builder.add(item, cleanString(Registries.ITEM.getId(item), false))
        );
        builder.add(NeMuelchItems.DICE, cleanString(Registries.ITEM.getId(NeMuelchItems.DICE), false));

        builder.add("tooltip.nemuelch.glove.line_1", "Hits taken: ");
        builder.add("tooltip.nemuelch.chained_mace.loaded_block", "Loaded Material: ");
        builder.add("tooltip.nemuelch.smoking_pipe.filling", "Loaded Effects: ");
        builder.add("tooltip.nemuelch.rope_modifier.line0", "Started new Rope at:  [%s %s %s]");
        builder.add("tooltip.nemuelch.rope_modifier.line1", "§e[Interact]§r with two positions to create a new rope");
        builder.add("tooltip.nemuelch.rope_modifier.line2", "§e[Sneak]§r + §e[Interact]§r on selected ropes to open rope settings");
        builder.add("tooltip.nemuelch.rope_modifier.line3", "Hold §e[Interact]§r to clear stored rope points");

        builder.add(NeMuelchBlocks.ROTTEN_MEAT, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.ROTTEN_MEAT), false));
        builder.add(NeMuelchBlocks.ROTTEN_TREE_LOG, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.ROTTEN_TREE_LOG), false));
        builder.add(NeMuelchBlocks.ROTTEN_TREE_SAPLING, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.ROTTEN_TREE_SAPLING), false));
        builder.add(NeMuelchBlocks.ADVANCED_FOG, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.ADVANCED_FOG), false));
        builder.add(NeMuelchBlocks.WATER_CRATE, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.WATER_CRATE), true));
        builder.add(NeMuelchBlocks.WALL_LANTERN, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.WALL_LANTERN), false));
        NeMuelchBlocks.CRYSTALS.forEach(crystalBlock -> builder.add(crystalBlock, cleanString(Registries.BLOCK.getId(crystalBlock), true)));
        builder.add(NeMuelchBlocks.SPIKE_TRAP, cleanString(Registries.BLOCK.getId(NeMuelchBlocks.SPIKE_TRAP), false));

        builder.add("sound." + NeMuelchSounds.SQUIRT.getId().toTranslationKey(), "Something Squirted");
        builder.add("sound." + NeMuelchSounds.EATING_CRUNCHY.getId().toTranslationKey(), "Crunchy Eating");
        builder.add("sound." + NeMuelchSounds.EATING_DIGESTION.getId().toTranslationKey(), "Digestion Growled");
        builder.add("sound." + NeMuelchSounds.HUMAN_GROWL.getId().toTranslationKey(), "Growl");
        builder.add("sound." + NeMuelchSounds.HIT_DEITY.getId().toTranslationKey(), "Hit by something which does not exist");
        builder.add("sound." + NeMuelchSounds.ANCIENT_CREATURE_CALL_1.getId().toTranslationKey(), "Something ancient called");
        builder.add("sound." + NeMuelchSounds.PULL_UP.getId().toTranslationKey(), "Pull");
        builder.add("sound." + NeMuelchSounds.CRYPTIC_CHANT_01.getId().toTranslationKey(), "Who Are you?");
        builder.add("sound." + NeMuelchSounds.CRYPTIC_CHANT_02.getId().toTranslationKey(), "You can't hide");
        builder.add("sound." + NeMuelchSounds.CRYPTIC_POEM_01.getId().toTranslationKey(), "Where is the Captain?");
        builder.add("sound." + NeMuelchSounds.CHILD_GIGGLE.getId().toTranslationKey(), "A! ?Happy? Child?");
        builder.add("sound." + NeMuelchSounds.CHILD_LAUGH_1.getId().toTranslationKey(), "A! ?Laughing? Child?");
        builder.add("sound." + NeMuelchSounds.CHILD_LAUGH_2.getId().toTranslationKey(), "A! ?Laughing? Child?");
        builder.add("sound." + NeMuelchSounds.ENTITY_ACID_BURN.getId().toTranslationKey(), "Acid sizzles");
        builder.add("sound." + NeMuelchSounds.LAUNCHER_LAUNCH.getId().toTranslationKey(), "Catapult released");
        builder.add("sound." + NeMuelchSounds.LAUNCHER_TURN.getId().toTranslationKey(), "Launcher scrapped");
        builder.add("sound." + NeMuelchSounds.RICOCHET.getId().toTranslationKey(), "Ricochet twirled");
        builder.add("sound." + NeMuelchSounds.IMPACT_HEAVY.getId().toTranslationKey(), "Heavy Impact");
        builder.add("sound." + NeMuelchSounds.COMB.getId().toTranslationKey(), "Comb Brushes");
        builder.add("sound." + NeMuelchSounds.WOLF_HOWL.getId().toTranslationKey(), "Howl Echoed");
        builder.add("sound." + NeMuelchSounds.COUGH.getId().toTranslationKey(), "Cough");
        builder.add("sound." + NeMuelchSounds.EXPLOSION_CRUMBLING.getId().toTranslationKey(), "Explosion Crumbled");
        builder.add("sound." + NeMuelchSounds.MAGIC_CHARGE_UP.getId().toTranslationKey(), "Charging Started");
        builder.add("sound." + NeMuelchSounds.MAGIC_CHARGE_UP_CRUSHED.getId().toTranslationKey(), "Charging Started");
        builder.add("sound." + NeMuelchSounds.MAGIC_CHARGE_DOWN.getId().toTranslationKey(), "Charging Ends");
        builder.add("sound." + NeMuelchSounds.MAGIC_CHARGE_DOWN_CRUSHED.getId().toTranslationKey(), "Charging Ends");
        builder.add("sound." + NeMuelchSounds.ENVIRONMENT_MOUNTAIN.getId().toTranslationKey(), "Wind Howls");
        builder.add("sound." + NeMuelchSounds.ENVIRONMENT_UNDERWATER.getId().toTranslationKey(), "Water Flows");
        builder.add("sound." + NeMuelchSounds.PLANT_SWING.getId().toTranslationKey(), "Swinging");
        builder.add("sound." + NeMuelchSounds.KINDLE.getId().toTranslationKey(), "Kindling");
        builder.add("sound." + NeMuelchSounds.SCREAM_ANGUISH.getId().toTranslationKey(), "Anguished Scream");
        builder.add("sound." + NeMuelchSounds.SHEARS_SNAP.getId().toTranslationKey(), "Shears Snapped");
        builder.add("sound." + NeMuelchSounds.SWOOSH.getId().toTranslationKey(), "Swoosh");
        builder.add("sound." + NeMuelchSounds.TEXTURE_DARK_GROWL_LOOP.getId().toTranslationKey(), "Fabric moves behind reality");
        builder.add("sound." + NeMuelchSounds.HIT_GLITCH_ERROR_01.getId().toTranslationKey(), "Something intangible was struck");
        builder.add("sound." + NeMuelchSounds.SPIKE_TRAP_EXPOSE.getId().toTranslationKey(), "Spikes exposed");
        builder.add("sound." + NeMuelchSounds.SPIKE_TRAP_RETRACT.getId().toTranslationKey(), "Spikes retracted");
        builder.add("sound." + NeMuelchSounds.PIERCE.getId().toTranslationKey(), "Something pierced");
        builder.add("sound." + NeMuelchSounds.HIT_REGAIN.getId().toTranslationKey(), "A hit was rewarded");
        builder.add("sound." + NeMuelchSounds.METAL_STRIKE.getId().toTranslationKey(), "Metal Struck");
        builder.add("sound." + NeMuelchSounds.METAL_RELEASE.getId().toTranslationKey(), "Metal Released");
        for (SoundEvent sound : NeMuelchSounds.CREATURE_SMALL_VOCALS) {
            builder.add("sound." + sound.getId().toTranslationKey(), "Creature noises");
        }
        builder.add("sound." + NeMuelchSounds.SNEEZE_01.getId().toTranslationKey(), "Sneezed");

        for (SoundEvent monsterSound : NeMuelchSounds.MONSTERS) {
            builder.add("sound." + monsterSound.getId().toTranslationKey(), "A creature called");
        }
        for (SoundEvent hornSound : NeMuelchSounds.HORN_FOGHORNS) {
            builder.add("sound." + hornSound.getId().toTranslationKey(), "A faraway sound");
        }
        builder.add("sound." + NeMuelchSounds.HUH.getId().toTranslationKey(), "Huh");
        builder.add("sound." + NeMuelchSounds.LAUGH_EXECUTIONER.getId().toTranslationKey(), "HAHHHAAHAHAAHAHHAAA");
        builder.add("sound." + NeMuelchSounds.SIGH_EXECUTIONER.getId().toTranslationKey(), "AAAARRRGHHH");

        builder.add(NeMuelchStatusEffects.DEFERRED_HEALTH, "Imminent Health");
        builder.add(NeMuelchStatusEffects.DEFERRED_DAMAGE, "Imminent Damage");
        builder.add(NeMuelchStatusEffects.EXECUTION, "Execution");
        builder.add(NeMuelchStatusEffects.REBOUND, "Rebound");
        builder.add(NeMuelchStatusEffects.ACID_BURN, "Acidic Dissolution");
        builder.add(NeMuelchStatusEffects.REGAIN, "Regain");
        builder.add(NeMuelchStatusEffects.NATURES_PATH, "Nature's Path");

        builder.add("death.attack.execution", "%s was executed");
        builder.add("death.attack.execution.item", "%s was executed by %s using %s");
        builder.add("death.attack.execution.player", "%s was executed by %s");
        builder.add("death.attack.acid_burn", "%s dissolved in acid");
        builder.add("death.attack.acid_burn.item", "%s was dissolved by %s using %s");
        builder.add("death.attack.acid_burn.player", "%s was dissolved by %s");
        builder.add("death.attack.piercing", "%s was pierced to death");
        builder.add("death.attack.piercing.item", "%s was pierced to death by %s using %s");
        builder.add("death.attack.piercing.player", "%s was pierced to death by %s");

        builder.add("block.nemuelch.water_crate.error_not_enough_fluid", "Not enough fluid in Crate: %s/%s Buckets");
        builder.add("block.nemuelch.water_crate.error_wrong_fluid", "Wrong Fluid");

        for (Potion potion : NeMuelchPotions.ALL_POTIONS) {
            String potionKey = potion.finishTranslationKey("item.minecraft.potion.effect.");
            builder.add(potionKey, "Potion of " + cleanString(Registries.POTION.getId(potion), false));
            String splashPotionKey = potion.finishTranslationKey("item.minecraft.splash_potion.effect.");
            builder.add(splashPotionKey, "Splash Potion of " + cleanString(Registries.POTION.getId(potion), false));
            String lingeringPotionKey = potion.finishTranslationKey("item.minecraft.lingering_potion.effect.");
            builder.add(lingeringPotionKey, "Lingering Potion of " + cleanString(Registries.POTION.getId(potion), false));
            String tippedArrowKey = potion.finishTranslationKey("item.minecraft.tipped_arrow.effect.");
            builder.add(tippedArrowKey, "Arrow of " + cleanString(Registries.POTION.getId(potion), false));
        }

        for (MiasmaItem miasmaItem : NeMuelchItems.MIASMA_ITEMS) {
            builder.add(miasmaItem, cleanString(Registries.ITEM.getId(miasmaItem), true));
        }
        for (SmokingPipeItem smokingPipe : NeMuelchItems.SMOKING_PIPES) {
            builder.add(smokingPipe, cleanString(Registries.ITEM.getId(smokingPipe), true));
        }

        builder.add(EntitySlowingFeature.HINT_TRANSLATION_KEY, "Speed: %s%%");

        builder.add(KeyBindEvents.SLOWING_KEY_BIND.getTranslationKey(), "Reduce Movement (With Mousewheel)");

        builder.add("info.nemuelch.entity_left", "%s previously left this area");
        builder.add("info.nemuelch.entity_left.no_name", "Something previously left this area");
        builder.add("info.nemuelch.atmospheric_acid.start", "Your lungs sting");
        builder.add("info.nemuelch.atmospheric_acid.end", "You feel a fresh breeze of air in your lungs");
        builder.add("info.nemuelch.comb_session.cancel", "Comb session canceled");
        builder.add("info.nemuelch.comb_session.success", "Comb session finished");
        builder.add("info.nemuelch.comb_session.cooldown", "Target has Comb session cooldown (%s)");
        builder.add("info.nemuelch.direct_message.blocked", "%s blocked direct messages");
        builder.add("info.nemuelch.notification_zone.enter", "%s entered %s notification zone");
        builder.add("info.nemuelch.notification_zone.left", "%s left %s notification zone");
        builder.add("info.nemuelch.climbing_prevention_zone", "Region prevents climbing");
        builder.add("info.nemuelch.dice.result", "Result score: %s | Nearby resting dice sum: %s");
        builder.add("info.nemuelch.food_modification.apply_effects", "Your stomach turns upside down");
        builder.add("info.nemuelch.cargo_crate.not_empty", "Crate is not empty, remove content first");


        builder.add(NeMuelchBiomes.ACIDIC_PLAINS.getEntryId(), "Acidic Plains");
        builder.add(NeMuelchDimensions.BACKYARD.getEntryId(), "Backyard");

        builder.add("screen.nemuelch.rope_modification.title", "Rope Modification");
        builder.add("screen.nemuelch.rope_modification.pos_a", "Position A: [%s %s %s]");
        builder.add("screen.nemuelch.rope_modification.pos_b", "Position B: [%s %s %s]");
        builder.add("screen.nemuelch.rope_modification.segments", "Segments");
        builder.add("screen.nemuelch.rope_modification.width", "Width");
        builder.add("screen.nemuelch.rope_modification.slack", "Slack");
        builder.add("screen.nemuelch.rope_modification.stable", "Stable");
        builder.add("screen.nemuelch.rope_modification.resegment", "ReSegment");
        builder.add("screen.nemuelch.generic.update", "Update");
        builder.add("screen.nemuelch.generic.delete", "Delete");

        builder.add("container.nemuelch.cargo_crate", "Cargo Crate");
        builder.add("container.nemuelch.cargo_crate.button.amount", "%s");
        builder.add("container.nemuelch.cargo_crate.button.amount_all", "All");
        builder.add("container.nemuelch.cargo_crate.empty", "Empty");
        builder.add("container.nemuelch.cargo_crate.percentage", "%s%%");
        builder.add("container.nemuelch.cargo_crate.ratio", "%s / %s filled");
        builder.add("container.nemuelch.cargo_crate.recent", "Recent Items");
        builder.add("container.nemuelch.cargo_crate.extract", "Extract");

        for (Enchantment entry : NeMuelchEnchantments.ALL_ENCHANTMENTS) {
            builder.add(entry, cleanString(Registries.ENCHANTMENT.getId(entry), false));
        }

        try {
            Path existingFilePath = dataOutput.getModContainer().findPath("assets/%s/lang/en_us.existing.json".formatted(NeMuelch.MOD_ID)).orElseThrow();
            builder.add(existingFilePath);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add existing language file!", e);
        }
    }

    public static String cleanString(@Nullable Identifier identifier, boolean reverse) {
        if (identifier == null) throw new NullPointerException("Not a valid Identifier for clean String Translation");
        List<String> input = List.of(identifier.getPath().split("/"));
        List<String> words = Arrays.asList(input.get(input.size() - 1).split("_"));
        return cleanMergedString(words, reverse);
    }

    public static String cleanMergedString(List<String> input, boolean reverse) {
        List<String> words = new ArrayList<>(input);
        if (reverse) Collections.reverse(words);
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);
            char capitalized = Character.toUpperCase(word.charAt(0));
            output.append(capitalized).append(word.substring(1));
            if (i < words.size() - 1) {
                output.append(" ");
            }
        }
        return output.toString();
    }
}
