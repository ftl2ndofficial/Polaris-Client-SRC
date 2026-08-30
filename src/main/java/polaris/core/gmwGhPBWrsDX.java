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


import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinNT.HRESULT;
import com.sun.jna.win32.StdCallLibrary;

@nGBvL
@SRt3sbY
@esYAbDw
public interface gmwGhPBWrsDX extends StdCallLibrary {
   gmwGhPBWrsDX INSTANCE = (gmwGhPBWrsDX)Native.load("dwmapi", gmwGhPBWrsDX.class);

   HRESULT DwmSetWindowAttribute(HWND var1, int var2, Pointer var3, int var4);
}
