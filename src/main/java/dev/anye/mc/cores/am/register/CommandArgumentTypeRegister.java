package dev.anye.mc.cores.am.register;

import dev.anye.mc.cores.Cores;
import dev.anye.mc.cores.am.listen.ListenArgument;
import dev.anye.mc.cores.register.Register;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.function.Supplier;

public class CommandArgumentTypeRegister {
	public static final Register<SerializableArgument.Type<?>> ARGUMENT_TYPE_INFO_REGISTER = new Register<>(BuiltInRegistries.COMMAND_ARGUMENT_TYPE, Cores.MOD_ID);
	public static final DeferredHolder<SerializableArgument.Type<?>, SerializableArgument.Type<ListenArgument>> LISTEN = register("listen",()-> ListenArgument.TYPE);


	// SerializableArgument.Type<SerializableArgument.ContextFree<A>>
	public static <A extends SerializableArgument.Type<?>> DeferredHolder<SerializableArgument.Type<?>,A> register(String name, Supplier<A> constructor){
		return ARGUMENT_TYPE_INFO_REGISTER.register(name,constructor);
	}

	public static void register(IEventBus eventBus) {
		ARGUMENT_TYPE_INFO_REGISTER.register(eventBus);
	}
}
