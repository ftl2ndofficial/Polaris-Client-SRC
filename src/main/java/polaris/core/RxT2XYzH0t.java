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


import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.text.MutableText;
import net.minecraft.registry.Registries;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;

@SRt3sbY
@dtp3NYrM8Z
@Ml5nP
@nGBvL
public final class RxT2XYzH0t extends kmuTHKFfuPhF {
   public RxT2XYzH0t() {
      super("blockesp", "Manage the Block ESP block list", "besp");
   }

   public void UDqAzwIktpbT(PSLKbkgElrVvTGa var1, String var2, String[] var3) {
      int var4 = this.kayWmPzj(var3);
      List var5 = Registries.BLOCK.getIds().stream().map(Identifier::toString).sorted().toList();
      a8zuZnQyq4 var6 = new a8zuZnQyq4(var5, 15);
      var6.setPage(var4);
      var6.display(() -> {
         this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
         this.logDirect("All blocks (" + var5.size() + ")");
         this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
      }, var2x -> this.kyCReSgQxQ(var1, String.valueOf(var2x)), var1.getPrefix() + String.valueOf(var2) + " blocks");
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      if (var2.length == 1) {
         return new QLxnIOx8BzvFiNoC().append("add", "remove", "del", "delete", "list", "clear", "blocks", "allblocks").filterPrefix(var2[0]).stream();
      }

      if (var2.length == 2) {
         String var3 = var2[0].toLowerCase(Locale.US);
         if (var3.equals("add")) {
            return Registries.BLOCK
               .getIds()
               .stream()
               .<String>map(Identifier::toString)
               .filter(var1x -> var1x.toLowerCase(Locale.US).contains(var2[1].toLowerCase(Locale.US)))
               .limit(50L);
         }

         if (var3.equals("remove") || var3.equals("del") || var3.equals("delete")) {
            return new QLxnIOx8BzvFiNoC().append(PmyhmRjZOUfhNuJl.getInstance().getBlockList().toArray(new String[0])).filterPrefix(var2[1]).stream();
         }
      }

      return Stream.empty();
   }

   public void y9czQbqHy(PSLKbkgElrVvTGa var1, PmyhmRjZOUfhNuJl var2, String[] var3) {
      if (var3.length < 2) {
         this.logDirect("Usage: blockesp remove <block>", Formatting.RED);
      } else {
         String var4 = this.hJNLCncXrcj(var3[1]);
         Identifier var5 = Identifier.tryParse(var4);
         String var6 = var4;
         if (var5 != null) {
            Block var7 = (Block)Registries.BLOCK.get(var5);
            if (var7 != null) {
               var6 = Registries.BLOCK.getId(var7).toString();
            }
         }

         if (!var2.hasBlock(var6)) {
            this.logDirect("Block not found in list: " + var6, Formatting.RED);
         } else {
            var2.removeBlockAndSave(var6);
            this.GM8jr7PsgC();
            this.logDirect("Block removed: " + var6, Formatting.GREEN);
         }
      }
   }

   public int kayWmPzj(String[] var1) {
      if (var1.length > 1) {
         try {
            return Math.max(1, Integer.parseInt(var1[1]));
         } catch (NumberFormatException var3) {
         }
      }

      return 1;
   }

   @Override
   public void execute(String var1, String[] var2) {
      PSLKbkgElrVvTGa var3 = PSLKbkgElrVvTGa.getInstance();
      PmyhmRjZOUfhNuJl var4 = PmyhmRjZOUfhNuJl.getInstance();
      String var5 = var2.length > 0 ? var2[0].toLowerCase(Locale.US) : "help";
      switch (var5) {
         case "add":
            this.ZSctIpcNw(var3, var4, var2);
            break;
         case "remove":
         case "del":
         case "delete":
            this.y9czQbqHy(var3, var4, var2);
            break;
         case "clear":
            this.MWJvTdM(var4);
            break;
         case "list":
            this.G4TWuFsn9j(var3, var1, var2);
            break;
         case "blocks":
         case "allblocks":
            this.UDqAzwIktpbT(var3, var1, var2);
            break;
         default:
            this.dxgimc();
      }
   }

   public MutableText aMzujg1(PSLKbkgElrVvTGa var1, String var2) {
      String var3 = var2.replace("minecraft:", "");
      MutableText var4 = Text.literal("  * " + var3).append(Text.literal(" (" + var2 + ")"));
      MutableText var5 = Text.literal("Click to remove " + var3);
      var4.setStyle(var4.getStyle().withHoverEvent(new ShowText(var5)).withClickEvent(new RunCommand(var1.getPrefix() + "blockesp remove " + var2)));
      return var4;
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Manage the block list used by Block ESP.",
         "Usage:",
         "> blockesp add <block>",
         "> blockesp remove <block>",
         "> blockesp list",
         "> blockesp clear",
         "> blockesp blocks"
      );
   }

   public void MWJvTdM(PmyhmRjZOUfhNuJl var1) {
      int var2 = var1.size();
      var1.clearAndSave();
      this.GM8jr7PsgC();
      this.logDirect("BlockESP list cleared. Removed: " + var2, Formatting.GREEN);
   }

   public void dxgimc() {
      this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
      this.logDirect("BLOCK ESP");
      this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
      this.logDirect("> blockesp add <block> - add block");
      this.logDirect("> blockesp remove <block> - remove block");
      this.logDirect("> blockesp list - show saved blocks");
      this.logDirect("> blockesp clear - clear the list");
      this.logDirect("> blockesp blocks - show all blocks");
      this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
   }

   public String hJNLCncXrcj(String var1) {
      String var2 = var1.toLowerCase(Locale.US);
      if (!var2.contains(":")) {
         var2 = "minecraft:" + var2;
      }

      return var2;
   }

   public void ZSctIpcNw(PSLKbkgElrVvTGa var1, PmyhmRjZOUfhNuJl var2, String[] var3) {
      if (var3.length < 2) {
         this.logDirect("Usage: blockesp add <block>", Formatting.RED);
      } else {
         String var4 = this.hJNLCncXrcj(var3[1]);
         Identifier var5 = Identifier.tryParse(var4);
         if (var5 == null) {
            this.logDirect("Invalid block id: " + var3[1], Formatting.RED);
         } else {
            Block var6 = (Block)Registries.BLOCK.get(var5);
            if (var6 != null && var6 != Blocks.AIR) {
               String var7 = Registries.BLOCK.getId(var6).toString();
               if (var2.hasBlock(var7)) {
                  this.logDirect("Block already in the list: " + var7, Formatting.RED);
               } else {
                  var2.addBlockAndSave(var7);
                  this.GM8jr7PsgC();
                  this.logDirect("Block added: " + var7, Formatting.GREEN);
               }
            } else {
               this.logDirect("Block not found: " + var3[1], Formatting.RED);
            }
         }
      }
   }

   public void G4TWuFsn9j(PSLKbkgElrVvTGa var1, String var2, String[] var3) {
      int var4 = this.kayWmPzj(var3);
      List var5 = PmyhmRjZOUfhNuJl.getInstance().getBlockList();
      if (var5.isEmpty()) {
         this.logDirect("BlockESP list is empty.", Formatting.RED);
      } else {
         a8zuZnQyq4 var6 = new a8zuZnQyq4(var5);
         var6.setPage(var4);
         var6.display(() -> {
            this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
            this.logDirect("Block ESP list (" + var5.size() + ")");
            this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
         }, var2x -> this.aMzujg1(var1, String.valueOf(var2x)), var1.getPrefix() + String.valueOf(var2) + " list");
      }
   }

   public void GM8jr7PsgC() {
      BlockEspModule var1 = BlockEspModule.getInstance();
      if (var1 != null) {
         var1.getBlocksToHighlight().clear();
         var1.getBlocksToHighlight().addAll(PmyhmRjZOUfhNuJl.getInstance().getBlocks());
      }
   }

   public MutableText kyCReSgQxQ(PSLKbkgElrVvTGa var1, String var2) {
      boolean var3 = PmyhmRjZOUfhNuJl.getInstance().hasBlock(var2);
      String var4 = var3 ? "[x]" : "[ ]";
      MutableText var5 = Text.literal("  " + var4 + " " + var2.replace("minecraft:", ""));
      String var6 = var3 ? var1.getPrefix() + "blockesp remove " + var2 : var1.getPrefix() + "blockesp add " + var2;
      MutableText var7 = Text.literal(
         var3 ? "Click to remove" : "Click to add"
      );
      var5.setStyle(var5.getStyle().withHoverEvent(new ShowText(var7)).withClickEvent(new RunCommand(var6)));
      return var5;
   }
}
