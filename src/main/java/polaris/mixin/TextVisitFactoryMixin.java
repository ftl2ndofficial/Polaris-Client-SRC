package polaris.mixin;

import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import polaris.api.events.impl.TextFactoryEvent;
import polaris.manager.Manager;

@Mixin(value={TextVisitFactory.class})
public class TextVisitFactoryMixin {
    @ModifyArg(method={"visitFormatted(Ljava/lang/String;ILnet/minecraft/Style;Lnet/minecraft/CharacterVisitor;)Z"}, at=@At(value="INVOKE", target="Lnet/minecraft/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/Style;Lnet/minecraft/Style;Lnet/minecraft/CharacterVisitor;)Z", ordinal=0), index=0, require=0)
    private static String cataclysm$adjustText(String text) {
        TextFactoryEvent event = Manager.postEvent(new TextFactoryEvent(text));
        return event.getText();
    }
}

