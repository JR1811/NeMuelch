package net.shirojr.nemuelch.event.handler;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.shirojr.nemuelch.block.custom.SpikeTrapBlock;
import net.shirojr.nemuelch.block.custom.storage.CargoCrateBlock;
import net.shirojr.nemuelch.compat.cca.component.BlightChunkComponent;
import net.shirojr.nemuelch.compat.cca.component.RottenMeatDigestionComponent;
import net.shirojr.nemuelch.compat.cca.implementation.MonsterComponent;
import net.shirojr.nemuelch.compat.cca.util.BlightType;
import net.shirojr.nemuelch.entity.custom.DiceEntity;
import net.shirojr.nemuelch.init.NeMuelchBlocks;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.Set;

public class AttackEvents implements AttackEntityCallback, AttackBlockCallback, PlayerBlockBreakEvents.After {
    @Override
    public ActionResult interact(PlayerEntity player, World world, Hand hand, Entity entity, @Nullable EntityHitResult hitResult) {
        MonsterComponent monsterComponent = MonsterComponent.get(player);
        monsterComponent.getAbilities().onAttackOther(player, world, hand, entity, hitResult);
        if (entity instanceof DiceEntity diceEntity) diceEntity.onAttacked(player, hand, hitResult);
        return ActionResult.PASS;
    }

    @SuppressWarnings("RedundantIfStatement")
    @Override
    public ActionResult interact(PlayerEntity player, World world, Hand hand, BlockPos pos, Direction direction) {
        BlockState state = world.getBlockState(pos);
        MonsterComponent monsterComponent = MonsterComponent.get(player);
        monsterComponent.getAbilities().onAttackBlock(player, world, hand, pos, direction);

        if (state.isOf(NeMuelchBlocks.ROTTEN_MEAT) && world instanceof ServerWorld serverWorld) {
            RottenMeatDigestionComponent.get(world, pos)
                    .ifPresent(component -> component.finishProcessAndReset(serverWorld));
        }
        if (state.getBlock() instanceof SpikeTrapBlock spikeTrapBlock) {
            ActionResult spikeResult = spikeTrapBlock.onAttackBlock(player, state);
            if (spikeResult != ActionResult.PASS) {
                return spikeResult;
            }
        }
        if (state.getBlock() instanceof CargoCrateBlock cargoCrateBlock) {
            ActionResult crateResult = cargoCrateBlock.interact(player, world, hand, pos, direction);
            if (crateResult != ActionResult.PASS) {
                return crateResult;
            }
        }
        return ActionResult.PASS;
    }

    @Override
    public void afterBlockBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
        if (!(world instanceof ServerWorld serverWorld)) return;
        Optional<BlightChunkComponent> blightChunkComponent = BlightChunkComponent.maybeGet(serverWorld.getChunk(pos));
        if (blightChunkComponent.isEmpty()) return;
        BlightChunkComponent component = blightChunkComponent.get();
        if (component.isEmpty()) return;
        component.getBlightsOfPos(pos).forEach(type -> type.getActions().get().onBlockBroken(
                serverWorld, component.getTimeOfFirstInitializedBlight(), pos, player)
        );
        if (component.isBlighted(pos, BlightType.AIRBORNE)) return;
        component.clearPos(pos, Set.of());
    }
}
