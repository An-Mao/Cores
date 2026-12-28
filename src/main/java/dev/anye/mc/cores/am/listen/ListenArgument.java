package dev.anye.mc.cores.am.listen;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.arguments.IdentifierArgument;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ListenArgument implements SerializableArgument.ContextFree<Identifier> {

	public static final ListenArgument INSTANCE = new ListenArgument();
	public static final SerializableArgument.Type<ListenArgument> TYPE = SerializableArgument.singletonType(INSTANCE);
	private static final Collection<String> EXAMPLES = List.of("foo", "foo:bar", "012");
	public static ListenArgument listen() {
		return new ListenArgument();
	}

	@Override
	public CompletableFuture<Suggestions> listSuggestions(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
		ListenRegister.LISTEN_REGISTER.getRegistry().asHolderIdMap().forEach(listenHolder -> {
		Identifier k = listenHolder.key().identifier();
		builder.suggest(k.toString(), Component.translatable("listen." + k.toLanguageKey()));
	});
		return builder.buildFuture();
	}


	@Override
	public SerializableArgument.Type<ListenArgument> type() {
		return TYPE;
	}

	public static ArgumentType<Identifier> id() {
		return INSTANCE.toBrigadier();
	}

	public static Identifier getId(CommandContext<?> context, String name) {
		return context.getArgument(name, Identifier.class);
	}

	public Identifier parse(StringReader reader) throws CommandSyntaxException {
		return Identifier.read(reader);
	}

	@Override
	public Collection<String> getExamples() {
		return EXAMPLES;
	}
}
