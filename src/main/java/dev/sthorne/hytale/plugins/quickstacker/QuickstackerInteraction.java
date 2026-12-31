package dev.sthorne.hytale.plugins.quickstacker;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.client.SimpleBlockInteraction;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkGrid;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import org.joml.Vector3i;

public class QuickstackerInteraction extends SimpleBlockInteraction {
    public static final BuilderCodec<QuickstackerInteraction> CODEC = BuilderCodec
            .builder(QuickstackerInteraction.class, QuickstackerInteraction::new).build();

    @Override
    protected void interactWithBlock(@Nonnull World world, @Nonnull CommandBuffer<EntityStore> commandBuffer,
            @Nonnull InteractionType type, @Nonnull InteractionContext interactionContext,
            @Nullable ItemStack itemInHand,
            @Nonnull ChunkGrid chunkGrid, @Nonnull Vector3i targetBlock, @Nonnull CooldownHandler cooldownHandler) {
        var ref = interactionContext.getEntity();
        var store = ref.getStore();
        var playerRef = store.getComponent(ref, PlayerRef.getComponentType());
        if (playerRef == null)
            return;
        StackToNearbyCommand.quickStackToNearbyChests(playerRef);
    }

    @Override
    protected void simulateInteractWithBlock(@Nonnull InteractionType type, @Nonnull InteractionContext context,
            @Nullable ItemStack itemInHand, @Nonnull World world, @Nonnull ChunkGrid chunkGrid,
            @Nonnull Vector3i targetBlock) {

    }
}
