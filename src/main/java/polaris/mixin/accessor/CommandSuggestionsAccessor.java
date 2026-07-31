package polaris.mixin.accessor;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ChatInputSuggestor.class})
public interface CommandSuggestionsAccessor {
    @Accessor(value="pendingSuggestions")
    public CompletableFuture<Suggestions> getPendingSuggestions();

    @Accessor(value="pendingSuggestions")
    public void setPendingSuggestions(CompletableFuture<Suggestions> var1);

    @Accessor(value="parse")
    public ParseResults<?> getCurrentParse();

    @Accessor(value="parse")
    public void setCurrentParse(ParseResults<?> var1);

    @Accessor(value="currentParseIsCommand")
    public void setCurrentParseIsCommand(boolean var1);

    @Accessor(value="currentParseIsMessage")
    public void setCurrentParseIsMessage(boolean var1);

    @Accessor(value="messages")
    public List<OrderedText> getCommandUsage();

    @Invoker(value="updateUsageInfo")
    public void invokeUpdateUsageInfo(ParseResults<?> var1, Suggestions var2);
}

