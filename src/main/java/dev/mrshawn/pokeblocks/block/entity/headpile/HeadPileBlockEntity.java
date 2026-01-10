package dev.mrshawn.pokeblocks.block.entity.headpile;

import dev.mrshawn.pokeblocks.block.entity.PokedollBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import org.jetbrains.annotations.Nullable;

public abstract class HeadPileBlockEntity extends PokedollBlockEntity {

	private int currentTextureIndex = 0;

	public HeadPileBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state) {
		super(blockEntityType, pos, state);
	}

	// Override this method to create sync packet
	@Nullable
	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	// This is crucial - it tells the game what data to sync
	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider provider) {
		CompoundTag nbt = new CompoundTag();
		this.saveAdditional(nbt, provider);
		return nbt;
	}

	@Override
	protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider provider) {
		super.saveAdditional(nbt, provider);
		nbt.putInt("TextureIndex", currentTextureIndex);
	}

	@Override
	protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider provider) {
		super.loadAdditional(nbt, provider);
		if (nbt.contains("TextureIndex")) {
			currentTextureIndex = nbt.getInt("TextureIndex");
			// Make sure index is in bounds
			currentTextureIndex = Math.min(currentTextureIndex, getTexturePaths().length - 1);
		}

		// This forces a visual refresh on the client
		if (level != null && level.isClientSide()) {
			level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
		}
	}

	public boolean cycleModelAndTexture() {
		// Check if we should move to next model or texture
		if (currentTextureIndex == getTexturePaths().length - 1) {
			return false;
		}
		currentTextureIndex = (currentTextureIndex + 1) % getTexturePaths().length;

		// Mark for sync with client
		setChanged();

		// If we're on the server, need to explicitly sync with clients
		if (level != null && !level.isClientSide()) {
			level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
		}
		return true;
	}

	public String getModelPath() {
		return getModelPaths()[currentTextureIndex]; // Get directly from array for safety
	}

	public String getTexturePath() {
		return getTexturePaths()[currentTextureIndex]; // Get directly from array for safety
	}

	abstract public String[] getModelPaths();
	abstract public String[] getTexturePaths();

}
