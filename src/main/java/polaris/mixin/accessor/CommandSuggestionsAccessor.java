package polaris.mixin.accessor;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChatInputSuggestor.class)
public interface CommandSuggestionsAccessor {
   @Accessor("parse")
   void setCurrentParse(ParseResults<?> var1);

   @Accessor("pendingSuggestions")
   void setPendingSuggestions(CompletableFuture<Suggestions> var1);

   @Accessor("parse")
   ParseResults<?> getCurrentParse();

   @Accessor("messages")
   List<OrderedText> getCommandUsage();

   @Accessor("pendingSuggestions")
   CompletableFuture<Suggestions> getPendingSuggestions();
}
