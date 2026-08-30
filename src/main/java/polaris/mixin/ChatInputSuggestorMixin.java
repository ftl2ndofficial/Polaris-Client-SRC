package polaris.mixin;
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


import polaris.core.OIgBDJJqasrZoZCmGD;
import polaris.core.SEM94wVxyfftRmvERT;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.text.OrderedText;
import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatInputSuggestor.class)
public abstract class ChatInputSuggestorMixin {
   @Shadow
   @Final
   TextFieldWidget textField;
   @Shadow
   @Final
   private List<OrderedText> messages;
   @Shadow
   private ParseResults<?> parse;
   @Shadow
   private CompletableFuture<Suggestions> pendingSuggestions;
   @Shadow
   private SuggestionWindow window;
   @Shadow
   boolean completingSuggestions;

   @Shadow
   public abstract void show(boolean var1);

   @Inject(method = "refresh()V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$updateCommandInfo(CallbackInfo ci) {
      String text = this.textField.getText();
      int cursor = this.textField.getCursor();
      String prefix = text.substring(0, Math.min(text.length(), cursor));
      OIgBDJJqasrZoZCmGD event = SEM94wVxyfftRmvERT.postEvent(new OIgBDJJqasrZoZCmGD(prefix));
      if (event.isCancelled()) {
         ci.cancel();
      } else if (event.getCompletions() != null) {
         ci.cancel();
         this.parse = null;
         if (!this.completingSuggestions) {
            this.textField.setSuggestion(null);
            this.window = null;
            this.messages.clear();
            String[] completions = event.getCompletions();
            if (completions.length == 0) {
               this.pendingSuggestions = Suggestions.empty();
            } else {
               int lastSpace = prefix.lastIndexOf(32);
               StringRange range = StringRange.between(lastSpace + 1, prefix.length());
               List<Suggestion> suggestionList = Stream.of(completions).map(value -> new Suggestion(range, value)).toList();
               Suggestions suggestions = new Suggestions(range, suggestionList);
               this.pendingSuggestions = CompletableFuture.completedFuture(suggestions);
               this.show(true);
            }
         }
      }
   }
}
