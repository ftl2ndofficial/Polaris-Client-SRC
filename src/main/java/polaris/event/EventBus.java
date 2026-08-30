package polaris.event;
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


import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@SRt3sbY
@dtp3NYrM8Z
@VaQXV
@Ml5nP
@nGBvL
public final class EventBus {
   private final Map<Class<? extends Event>, YEbxFRsUS6> listenerCache;
   private final Map<Object, List<OHXKjotvdQk7ZOK>> ownerSubscriptions;
   public final AtomicLong orderCounter;
   public final AtomicLong registryVersion;
   public final Set<String> reportedFailures;
   private final Map<Class<? extends Event>, CopyOnWriteArrayList<ahNKOjVsXL8mmHqSFx<?>>> listeners = new ConcurrentHashMap<>();

   public EventBus() {
      this.listenerCache = new ConcurrentHashMap<>();
      this.ownerSubscriptions = Collections.synchronizedMap(new IdentityHashMap<>());
      this.orderCounter = new AtomicLong();
      this.registryVersion = new AtomicLong();
      this.reportedFailures = ConcurrentHashMap.newKeySet();
   }

   public <T extends Event> OHXKjotvdQk7ZOK subscribe(Class<T> var1, YYokfUf3dhNlTFBQF<? super T> var2) {
      return this.sdcosIvcpk(var1, JjI1v3ojHD.NORMAL, false, var2, var2);
   }

   public ahNKOjVsXL8mmHqSFx<?>[] nSxI3dL(Class<? extends Event> var1) {
      ArrayList var2 = new ArrayList();

      for (java.util.Map.Entry var4 : ((java.util.Map<?,?>)this.listeners).entrySet()) {
         if (((Class)var4.getKey()).isAssignableFrom(var1)) {
            var2.addAll((Collection)var4.getValue());
         }
      }

      var2.sort(Comparator.<ahNKOjVsXL8mmHqSFx>comparingInt(var0 -> var0.getPriority().getOrder()).thenComparingLong(ahNKOjVsXL8mmHqSFx::getOrder));
      return (ahNKOjVsXL8mmHqSFx[]) (Object) var2.toArray(ahNKOjVsXL8mmHqSFx[]::new);
   }

   public void DglQ7egbmwcE(ahNKOjVsXL8mmHqSFx<?> var1, Event var2, Throwable var3) {
      Object var4 = var1.getOwner();
      String var5 = (var4 == null ? "?" : var4.getClass().getName()) + "#" + (var2 == null ? "?" : var2.getClass().getName()) + "#" + var3.getClass().getName();
      if (this.reportedFailures.add(var5)) {
         System.err
            .println(
               "[Polaris] Listener threw while handling "
                  + (var2 == null ? "null" : var2.getClass().getSimpleName())
                  + " (owner: "
                  + (var4 == null ? "unknown" : var4.getClass().getSimpleName())
                  + "). Further identical failures are suppressed."
            );
         new I1LaPMXxYKCui0v(var2, var3).printStackTrace();
      }
   }

   public List<Method> sn6Cm6yzygI(Class<?> var1) {
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();

      for (Class var4 = var1; var4 != null && var4 != Object.class; var4 = var4.getSuperclass()) {
         for (Method var8 : var4.getDeclaredMethods()) {
            if (!var8.isSynthetic()
               && !Modifier.isStatic(var8.getModifiers())
               && var3.add(var8.getName() + Arrays.toString(var8.getParameterTypes()))
               && var8.getAnnotation(F2Bz9ynN4nZas.class) != null) {
               var2.add(var8);
            }
         }
      }

      return var2;
   }

   private <T extends Event> OHXKjotvdQk7ZOK sdcosIvcpk(Class<T> var1, JjI1v3ojHD var2, boolean var3, YYokfUf3dhNlTFBQF<? super T> var4, Object var5) {
      if (var1 == null) {
         throw new oisP4aFeMcXhPba("Event type cannot be null");
      }

      if (var4 == null) {
         throw new oisP4aFeMcXhPba("Event listener cannot be null");
      }

      ahNKOjVsXL8mmHqSFx var6 = new ahNKOjVsXL8mmHqSFx(var1, var4, var2 == null ? JjI1v3ojHD.NORMAL : var2, var3, var5, this.orderCounter.incrementAndGet());
      this.listeners.computeIfAbsent(var1, var0 -> new CopyOnWriteArrayList<>()).add(var6);
      this.AvgEBnBfA();
      return new OHXKjotvdQk7ZOK(this, var1, var6);
   }

   public void unregister(Object var1) {
      if (var1 != null) {
         List var2 = this.ownerSubscriptions.remove(var1);
         if (var2 != null) {
            for (OHXKjotvdQk7ZOK var4 : (List<OHXKjotvdQk7ZOK>) (Object) var2) {
               var4.unsubscribe();
            }
         }
      }
   }

   public void register(Object var1) {
      if (var1 == null) {
         throw new oisP4aFeMcXhPba("Event owner cannot be null");
      }

      this.unregister(var1);
      ArrayList var2 = new ArrayList();

      for (Method var4 : this.sn6Cm6yzygI(var1.getClass())) {
         var2.add(this.YIl6UmSPdbIo(var1, var4, var4.getAnnotation(F2Bz9ynN4nZas.class)));
      }

      if (!var2.isEmpty()) {
         this.ownerSubscriptions.put(var1, var2);
      }
   }

   public <T extends Event> T post(T var1) {
      if (var1 == null) {
         throw new I1LaPMXxYKCui0v(null, new NullPointerException("event"));
      }

      ahNKOjVsXL8mmHqSFx[] var2 = this.hHWITYRP((Class<? extends Event>)var1.getClass());

      for (ahNKOjVsXL8mmHqSFx var6 : var2) {
         if (!(var1 instanceof mhFla0WOmzFyiOLzg8 var7 && var7.isCancelled() && !var6.isReceiveCancelled())) {
            this.sCaNQxZkK(var6, var1);
         }
      }

      return (T)var1;
   }

   public <T extends Event> OHXKjotvdQk7ZOK subscribe(Class<T> var1, JjI1v3ojHD var2, YYokfUf3dhNlTFBQF<? super T> var3) {
      return this.sdcosIvcpk(var1, var2, false, var3, var3);
   }

   public void AvgEBnBfA() {
      this.registryVersion.incrementAndGet();
      this.listenerCache.clear();
   }

   public void unsubscribe(Class<? extends Event> var1, ahNKOjVsXL8mmHqSFx<?> var2) {
      CopyOnWriteArrayList var3 = this.listeners.get(var1);
      if (var3 != null) {
         var3.remove(var2);
         if (var3.isEmpty()) {
            this.listeners.remove(var1);
         }

         this.AvgEBnBfA();
      }
   }

   public ahNKOjVsXL8mmHqSFx<?>[] hHWITYRP(Class<? extends Event> var1) {
      long var2 = this.registryVersion.get();
      YEbxFRsUS6 var4 = this.listenerCache.get(var1);
      if (var4 != null && var4.version() == var2) {
         return var4.listeners();
      }

      ahNKOjVsXL8mmHqSFx[] var5 = this.nSxI3dL(var1);
      if (this.registryVersion.get() == var2) {
         this.listenerCache.put(var1, new YEbxFRsUS6(var2, var5));
      }

      return var5;
   }

   public void sCaNQxZkK(ahNKOjVsXL8mmHqSFx<?> var1, Event var2) {
      try {
         ((YYokfUf3dhNlTFBQF) (Object) var1.getListener()).invoke(var2);
      } catch (Throwable var4) {
         this.DglQ7egbmwcE(var1, var2, var4);
      }
   }

   public <T extends Event> OHXKjotvdQk7ZOK subscribe(Class<T> var1, JjI1v3ojHD var2, boolean var3, YYokfUf3dhNlTFBQF<? super T> var4) {
      return this.sdcosIvcpk(var1, var2, var3, var4, var4);
   }

   public OHXKjotvdQk7ZOK YIl6UmSPdbIo(Object var1, Method var2, F2Bz9ynN4nZas var3) {
      if (var2.getParameterCount() != 1) {
         throw new oisP4aFeMcXhPba("@SubscribeEvent method must have exactly one event parameter: " + var2);
      }

      Class var4 = var2.getParameterTypes()[0];
      if (!Event.class.isAssignableFrom(var4)) {
         throw new oisP4aFeMcXhPba("@SubscribeEvent parameter must implement Event: " + var2);
      }

      var2.setAccessible(true);
      Class var5 = var4;

      MethodHandle var6;
      try {
         var6 = MethodHandles.privateLookupIn(var2.getDeclaringClass(), MethodHandles.lookup()).unreflect(var2).bindTo(var1);
      } catch (IllegalAccessException var8) {
         throw new oisP4aFeMcXhPba("Cannot access @SubscribeEvent method: " + var2, var8);
      }

      YYokfUf3dhNlTFBQF var7 = var1x -> {
         try {
            var6.invoke((Event)var1x);
         } catch (Throwable var4x) {
            if (var4x instanceof Exception var5x) {
               throw var5x;
            } else if (var4x instanceof Error var3x) {
               throw var3x;
            } else {
               throw new I1LaPMXxYKCui0v(var1x, var4x);
            }
         }
      };
      return this.sdcosIvcpk(var5, var3.priority(), var3.receiveCancelled(), var7, var1);
   }
}
