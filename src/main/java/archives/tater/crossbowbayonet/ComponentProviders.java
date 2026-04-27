package archives.tater.crossbowbayonet;

import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;

import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class ComponentProviders {
    private static final Map<DataComponentType<?>, Map<DataComponentType<?>, Function<?, ?>>> PROVIDERS = new ConcurrentHashMap<>();

    public static <T, U> void register(DataComponentType<T> provided, DataComponentType<U> provider, Function<U, @Nullable T> getValue) {
        PROVIDERS.computeIfAbsent(provided, _ -> new ConcurrentHashMap<>()).put(provider, getValue);
    }

    @SuppressWarnings("unchecked")
    private static <T, U> U apply(Function<T, ?> function, Object argument) {
        return (U) function.apply((T) argument);
    }

    public static <T> T getProvided(DataComponentGetter getter, DataComponentType<T> type) {
        var providers = PROVIDERS.get(type);
        if (providers == null) return null;

        return providers.entrySet().stream()
                .<@Nullable T>map(entry -> {
                    var providingValue = getter.get(entry.getKey());
                    if (providingValue == null) return null;
                    return apply(entry.getValue(), providingValue);
                })
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null);
    }
}
