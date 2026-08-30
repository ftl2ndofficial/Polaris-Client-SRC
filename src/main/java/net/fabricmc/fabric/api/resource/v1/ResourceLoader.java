package net.fabricmc.fabric.api.resource.v1;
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


import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;

public class ResourceLoader {
    public static final ResourceLoader INSTANCE = new ResourceLoader();

    public static ResourceLoader get(ResourceType type) {
        return INSTANCE;
    }

    public void registerReloader(Identifier id, SimpleResourceReloader<?> reloader) {
    }
}
