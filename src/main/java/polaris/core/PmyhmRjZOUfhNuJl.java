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


import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@SRt3sbY
@esYAbDw
@VaQXV
@Ml5nP
@dtp3NYrM8Z
public final class PmyhmRjZOUfhNuJl {
   public static final String KEY = "blocks";
   public final Set<String> blocks = new CopyOnWriteArraySet<>();
   public static final String FILE_NAME = "blockesp";
   public static PmyhmRjZOUfhNuJl instance;

   public PmyhmRjZOUfhNuJl() {
   }

   public static PmyhmRjZOUfhNuJl getInstance() {
      if (instance == null) {
         instance = new PmyhmRjZOUfhNuJl();
      }

      return instance;
   }

   public void save() {
      bCg3TgNobM5lczCU.saveStringList("blockesp", "blocks", this.getBlockList());
   }

   public boolean removeBlockAndSave(String var1) {
      boolean var2 = this.removeBlock(var1);
      if (var2) {
         this.save();
      }

      return var2;
   }

   public boolean hasBlock(String var1) {
      return this.blocks.contains(var1);
   }

   public void load() {
      this.blocks.clear();
      this.blocks.addAll(bCg3TgNobM5lczCU.loadStringList("blockesp", "blocks"));
   }

   public void clearAndSave() {
      this.clear();
      this.save();
   }

   public boolean removeBlock(String var1) {
      return this.blocks.remove(var1);
   }

   public int size() {
      return this.blocks.size();
   }

   public void clear() {
      this.blocks.clear();
   }

   public List<String> getBlockList() {
      return new ArrayList<>(this.blocks);
   }

   public void addBlock(String var1) {
      if (var1 != null && !var1.isBlank()) {
         this.blocks.add(var1);
      }
   }

   public void addBlockAndSave(String var1) {
      this.addBlock(var1);
      this.save();
   }

   public Set<String> getBlocks() {
      return this.blocks;
   }
}
