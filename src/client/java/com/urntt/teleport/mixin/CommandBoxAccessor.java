package com.urntt.teleport.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBox;
import net.minecraft.commands.ParseContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the Brigadier dispatcher of a command tree, such as the client's {@code SuggestionBox}, so the mod can add
 * its nodes to it. The tests read the tree through it as well.
 */
@Mixin(CommandBox.class)
public interface CommandBoxAccessor {
	@Accessor("dispatcher")
	<C extends ParseContext> CommandDispatcher<C> teleport$dispatcher();
}
