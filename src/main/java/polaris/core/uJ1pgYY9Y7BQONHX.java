package polaris.core;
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


import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

@VaQXV
@Ml5nP
@SRt3sbY
public class uJ1pgYY9Y7BQONHX {
   public final Map<String, eiWpOwQC0R5ish4> scripts = new ConcurrentHashMap<>();

   public void updateScript(String var1) {
      this.updateScript(var1, () -> true);
   }

   public void clearAll() {
      this.scripts.clear();
   }

   public void updateAll() {
      this.scripts.values().forEach(eiWpOwQC0R5ish4::update);
   }

   public eiWpOwQC0R5ish4 addScript(String var1, eiWpOwQC0R5ish4 var2) {
      if (!this.fTOirIl4bY(var1) && var2 != null) {
         return this.scripts.put(var1, var2);
      } else {
         throw new IllegalArgumentException("Script name or instance cannot be null or empty");
      }
   }

   public Set<String> getAllScriptNames() {
      return Collections.unmodifiableSet(this.scripts.keySet());
   }

   public void updateScript(String var1, Supplier<Boolean> var2) {
      if ((Boolean)var2.get() && !this.fTOirIl4bY(var1)) {
         this.scripts.computeIfPresent(var1, (var0, var1x) -> {
            var1x.update();
            return (eiWpOwQC0R5ish4)var1x;
         });
      }
   }

   public void cleanupAll() {
      this.scripts.forEach((var0, var1) -> var1.cleanup());
   }

   public boolean containsScript(String var1) {
      return !this.fTOirIl4bY(var1) && this.scripts.containsKey(var1);
   }

   public void cleanupScript(String var1) {
      if (!this.fTOirIl4bY(var1)) {
         this.scripts.computeIfPresent(var1, (var0, var1x) -> {
            var1x.cleanup();
            return (eiWpOwQC0R5ish4)var1x;
         });
      }
   }

   public Map<String, eiWpOwQC0R5ish4> getAllScripts() {
      return Collections.unmodifiableMap(this.scripts);
   }

   public boolean fTOirIl4bY(String var1) {
      return var1 == null || var1.trim().isEmpty();
   }

   public boolean finished(String var1) {
      return !this.fTOirIl4bY(var1) && this.getScript(var1).isPresent() && this.getScript(var1).get().isFinished();
   }

   public Optional<eiWpOwQC0R5ish4> getScript(String var1) {
      return this.fTOirIl4bY(var1) ? Optional.empty() : Optional.of(this.scripts.computeIfAbsent(var1, var0 -> new eiWpOwQC0R5ish4()));
   }

   public void removeScript(String var1) {
      if (!this.fTOirIl4bY(var1)) {
         this.scripts.remove(var1);
      }
   }
}
