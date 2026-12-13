package com.urntt.teleport.command;

import com.google.common.collect.Iterables;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.ParseContext;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ValidationWrapper;
import net.minecraft.commands.arguments.selector.EntitySelector;
import net.minecraft.commands.arguments.selector.EntitySelectorParser;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.storage.loot.Validatable;

/**
 * Vanilla's single-entity argument, except that target selectors are always allowed. The client evaluates them
 * itself, so the player's permission to use selectors on the server does not matter. It only lives in the client's
 * own command tree and is never sent anywhere, so it needs no registered argument type.
 */
public final class ClientEntityArgument extends EntityArgument {
	private ClientEntityArgument() {
		super(true, false);
	}

	public static ArgumentType<EntitySelector> entity() {
		return new ClientEntityArgument().toBrigadier();
	}

	public static EntitySelector getSelector(final CommandContext<?> context, final String name) {
		return context.getArgument(name, EntitySelector.class);
	}

	/** Parses like vanilla, including its single-entity check, but as if the source were allowed to use selectors. */
	@Override
	public EntitySelector parse(final StringReader reader, final ParseContext context) throws CommandSyntaxException {
		return super.parse(reader, new SelectorsAllowed(context));
	}

	/** Suggests like vanilla does for a source that is allowed to use selectors. */
	@Override
	public CompletableFuture<Suggestions> listSuggestions(final CommandContext<? extends SuggestionContext> context, final SuggestionsBuilder builder) {
		SuggestionContext source = context.getSource();
		StringReader reader = new StringReader(builder.getInput());
		reader.setCursor(builder.getStart());
		EntitySelectorParser parser = new EntitySelectorParser(reader, true);
		try {
			parser.parse();
		} catch (CommandSyntaxException ignored) {
			// Suggestions are still offered for incomplete input.
		}
		return parser.fillSuggestions(builder, suggestions ->
				SuggestionContext.suggest(Iterables.concat(source.onlinePlayerNames(), source.selectedEntities()), suggestions));
	}

	/** A parse context that allows selectors and otherwise answers like {@code context}. */
	private record SelectorsAllowed(ParseContext context) implements ParseContext {
		@Override
		public boolean allowsSelectors() {
			return true;
		}

		@Override
		public PermissionSet permissions() {
			return this.context.permissions();
		}

		@Override
		public HolderGetter.Provider holderGetters() {
			return this.context.holderGetters();
		}

		@Override
		public FeatureFlagSet enabledFeatures() {
			return this.context.enabledFeatures();
		}

		@Override
		public <T extends Validatable> ValidationWrapper<T> getOrCreateValidationWrapper(final Holder<T> element,
				final ContextKeySet contextKeySet) throws CommandSyntaxException {
			return this.context.getOrCreateValidationWrapper(element, contextKeySet);
		}
	}
}
