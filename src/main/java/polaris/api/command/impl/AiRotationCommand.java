package polaris.api.command.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.command.Command;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.AttackEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.ai.AiRotationTrainer;
import polaris.manager.Manager;
import polaris.screens.ailab.AiLabScreen;

public final class AiRotationCommand
extends Command {
    public AiRotationCommand() {
        super("ai", "AI rotation train / learn / run / lab", new String[0]);
        if (Manager.getInstance() != null && Manager.getInstance().getEventBus() != null) {
            Manager.getInstance().getEventBus().register(this);
        }
    }

    @Override
    public void execute(String label, String[] args) {
        if (args.length == 0) {
            this.logDirect("Usage: .ai <train|learn|run|stop|log|lab|profile|list>", Formatting.RED);
            this.logDirect(".ai profile new [name] | .ai profile delete [name]", Formatting.GRAY);
            return;
        }
        String op = args[0].toLowerCase(Locale.ROOT);
        if (args.length >= 2 && (op.equals("train") || op.equals("learn") || op.equals("run") || op.equals("profile"))) {
            this.logDirect(AiRotationTrainer.resolve26(args[1]));
        }
        String msg = switch (op) {
            case "train" -> AiRotationTrainer.resolve();
            case "learn" -> AiRotationTrainer.resolve4();
            case "run" -> {
                String r = AiRotationTrainer.resolve3();
                this.enableAiAura();
                yield r;
            }
            case "stop" -> AiRotationTrainer.resolve2();
            case "profile" -> {
                if (args.length >= 2 && args[1].equalsIgnoreCase("new")) {
                    if (args.length >= 3) {
                        yield AiRotationTrainer.createProfile(args[2]);
                    }
                    yield AiRotationTrainer.createNextProfile();
                }
                if (args.length >= 2 && args[1].equalsIgnoreCase("delete")) {
                    if (args.length >= 3) {
                        yield AiRotationTrainer.deleteProfile(args[2]);
                    }
                    yield AiRotationTrainer.deleteProfile(AiRotationTrainer.getDefaultValue());
                }
                if (args.length >= 2) {
                    yield AiRotationTrainer.resolve26(args[1]);
                }
                yield "Active profile: " + AiRotationTrainer.getDefaultValue() + " | .ai profile new [name]";
            }
            case "list" -> AiRotationTrainer.resolve28();
            case "log" -> "AI log: " + String.valueOf(AiRotationTrainer.resolve10().toAbsolutePath());
            case "lab" -> {
                MinecraftClient mc = MinecraftClient.getInstance();
                if (mc != null) {
                    mc.setScreen((Screen)new AiLabScreen());
                }
                yield "AI Lab \u043e\u0442\u043a\u0440\u044b\u0442.";
            }
            default -> "Usage: .ai <train|learn|run|stop|log|lab|profile|list>";
        };
        this.logDirect(msg);
    }

    private void enableAiAura() {
        AuraModule aura = AuraModule.getInstance();
        if (aura == null) {
            this.logDirect("Aura \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430.", Formatting.RED);
            AiRotationTrainer.resolve2();
            return;
        }
        if (!aura.mode.getModes().contains("AI")) {
            this.logDirect("\u0420\u0435\u0436\u0438\u043c AI \u0441\u0435\u0439\u0447\u0430\u0441 \u043e\u0442\u043a\u043b\u044e\u0447\u0451\u043d \u0432 Aura \u2014 \u0432\u043a\u043b\u044e\u0447\u0430\u0442\u044c \u043d\u0435\u0447\u0435\u0433\u043e.", Formatting.RED);
            return;
        }
        aura.mode.setValue("AI");
        if (!aura.isEnabled()) {
            aura.setEnabled(true);
        }
    }

    @SubscribeEvent
    private void onAttack(AttackEvent event) {
        if (event != null && event.getTarget() != null) {
            AiRotationTrainer.invoke(event.getTarget());
        }
    }

    @SubscribeEvent
    private void onTick(TickEvent.Pre event) {
        AiRotationTrainer.invoke2();
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        String op;
        if (args.length == 1) {
            String p = args[0].toLowerCase(Locale.ROOT);
            return Stream.of("train", "learn", "run", "stop", "log", "lab", "profile", "list").filter(s -> s.startsWith(p));
        }
        if (args.length == 2 && ((op = args[0].toLowerCase(Locale.ROOT)).equals("profile") || op.equals("run") || op.equals("train") || op.equals("learn"))) {
            String p = args[1].toLowerCase(Locale.ROOT);
            return AiRotationTrainer.resolve27().stream().filter(s -> s.toLowerCase(Locale.ROOT).startsWith(p));
        }
        return Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("AI rotation recorder / trainer / lab.", "Usage:", "> ai train [profile]", "> ai learn [profile]", "> ai run [profile]", "> ai stop", "> ai lab", "> ai profile <name|new|delete>", "> ai list", "> ai log");
    }
}

