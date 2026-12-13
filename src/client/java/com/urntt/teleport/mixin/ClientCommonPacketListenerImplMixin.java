package com.urntt.teleport.mixin;

import com.urntt.teleport.command.TeleportCommands;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the mod's command nodes to the command tree the server sends, so the chat suggests and highlights
 * {@code /tp @c} like a server command. The tree is replaced with every commands packet, which can arrive during
 * configuration as well as in game, so the nodes are added each time. Running the commands is up to
 * {@link ClientPacketListenerMixin}; these nodes only serve the chat.
 */
@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class ClientCommonPacketListenerImplMixin {
	@Shadow
	protected SuggestionBox commandSuggestions;

	@Inject(method = "handleCommands", at = @At("TAIL"))
	private void teleport$addCommandNodes(final ClientboundCommandsPacket packet, final CallbackInfo ci) {
		TeleportCommands.addTo(((CommandBoxAccessor) this.commandSuggestions).teleport$dispatcher());
	}
}
