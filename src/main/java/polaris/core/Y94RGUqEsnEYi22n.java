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


import java.util.Objects;
import java.util.UUID;

@Ml5nP
@nGBvL
@dtp3NYrM8Z
public final class Y94RGUqEsnEYi22n {
   public final boolean builtIn;
   public final B1FkJBSGtXLmHCn6nG state;
   public final String id;
   public final String name;

   public Y94RGUqEsnEYi22n(String var1, String var2, boolean var3, B1FkJBSGtXLmHCn6nG var4) {
      this.id = var1 != null && !var1.isBlank() ? var1 : UUID.randomUUID().toString();
      this.name = var2 != null && !var2.isBlank() ? var2 : "Theme";
      this.builtIn = var3;
      this.state = var4 == null ? B1FkJBSGtXLmHCn6nG.defaults() : var4;
   }

   public String name() {
      return this.name;
   }

   public B1FkJBSGtXLmHCn6nG state() {
      return this.state;
   }

   public boolean builtIn() {
      return this.builtIn;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.id);
   }

   public Y94RGUqEsnEYi22n withName(String var1) {
      return new Y94RGUqEsnEYi22n(this.id, var1, this.builtIn, this.state);
   }

   public String id() {
      return this.id;
   }

   public Y94RGUqEsnEYi22n withState(B1FkJBSGtXLmHCn6nG var1) {
      return new Y94RGUqEsnEYi22n(this.id, this.name, this.builtIn, var1);
   }

   public static Y94RGUqEsnEYi22n custom(String var0, B1FkJBSGtXLmHCn6nG var1) {
      return new Y94RGUqEsnEYi22n(UUID.randomUUID().toString(), var0, false, var1);
   }

   public static Y94RGUqEsnEYi22n builtin(String var0, String var1, B1FkJBSGtXLmHCn6nG var2) {
      return new Y94RGUqEsnEYi22n(var0, var1, true, var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof Y94RGUqEsnEYi22n var2 ? Objects.equals(this.id, var2.id) : false;
      }
   }
}
