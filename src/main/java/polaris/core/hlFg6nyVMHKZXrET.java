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


import java.awt.Color;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Ml5nP
@dtp3NYrM8Z
public final class hlFg6nyVMHKZXrET {
   public hlFg6nyVMHKZXrET() {
   }

   public static mTLiVBFDiqoL<?> of(Setting<?> var0) {
      return switch (var0.getType()) {
         case NUMBER -> BfPd0IfQVYmB((StringSetting)var0);
         case MODE -> spxgZbr((KeybindSetting)var0);
         case MULTI_MODE -> r0KC1AhTsE((BooleanSetting)var0);
         case COLOR -> YZMGDSkUwYo((ListSetting)var0);
         case BIND -> GoNdVm9Ob((BindSetting)var0);
         case BUTTON -> KgWcv2fZl((ColorSetting)var0);
         default -> nIubmc5k(var0);
      };
   }

   public static mTLiVBFDiqoL<Double> BfPd0IfQVYmB(final StringSetting var0) {
      return new Te18PiN7YRi<Double>(var0) {
         @Override
         public double step() {
            return var0.getStep();
         }

         @Override
         public double min() {
            return var0.getMin();
         }

         @Override
         public double max() {
            return var0.getMax();
         }
      };
   }

   public static mTLiVBFDiqoL<BGQxgKlDWAZ9mTia> moduleBind(final Module var0) {
      return new Te18PiN7YRi<BGQxgKlDWAZ9mTia>(var0.getBindSetting()) {
         public BGQxgKlDWAZ9mTia value() {
            return var0.getBind();
         }

         public void value(BGQxgKlDWAZ9mTia var1) {
            var0.setBind(var1);
         }

         @Override
         public BGQxgKlDWAZ9mTia bind() {
            return this.value();
         }

         @Override
         public void bind(BGQxgKlDWAZ9mTia var1) {
            this.value(var1);
         }
      };
   }

   public static mTLiVBFDiqoL<BGQxgKlDWAZ9mTia> GoNdVm9Ob(BindSetting var0) {
      return new Te18PiN7YRi<BGQxgKlDWAZ9mTia>(var0) {
         @Override
         public void bind(BGQxgKlDWAZ9mTia var1) {
            this.setting.setValue(var1);
         }

         @Override
         public BGQxgKlDWAZ9mTia bind() {
            return this.setting.getValue();
         }
      };
   }

   public static mTLiVBFDiqoL<Color> YZMGDSkUwYo(ListSetting var0) {
      return new Te18PiN7YRi<Color>(var0) {
         @Override
         public void color(Color var1) {
            this.setting.setValue(var1);
         }

         @Override
         public Color color() {
            return this.setting.getValue();
         }
      };
   }

   public static mTLiVBFDiqoL<Set<String>> r0KC1AhTsE(final BooleanSetting var0) {
      return new Te18PiN7YRi<Set<String>>(var0) {
         @Override
         public Set<String> selections() {
            return Set.copyOf(var0.getValue());
         }

         @Override
         public List<String> options() {
            return var0.getModes();
         }

         public void value(Set<String> var1) {
            var0.setValue(var1 == null ? Set.of() : new LinkedHashSet<>(var1));
         }

         @Override
         public void selected(String var1, boolean var2) {
            var0.setSelected(var1, var2);
         }
      };
   }

   public static <T> mTLiVBFDiqoL<T> nIubmc5k(Setting<?> var0) {
      return (Te18PiN7YRi<T>) new Te18PiN7YRi(var0);
   }

   public static mTLiVBFDiqoL<Runnable> KgWcv2fZl(final ColorSetting var0) {
      return new Te18PiN7YRi<Runnable>(var0) {
         @Override
         public void press() {
            var0.press();
         }
      };
   }

   public static mTLiVBFDiqoL<String> spxgZbr(final KeybindSetting var0) {
      return new Te18PiN7YRi<String>(var0) {
         @Override
         public List<String> options() {
            return var0.getModes();
         }
      };
   }
}
