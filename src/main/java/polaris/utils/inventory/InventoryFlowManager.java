package polaris.utils.inventory;

import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.util.Window;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.AbstractCommandBlockScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.StructureBlockScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import org.lwjgl.glfw.GLFW;
import polaris.IMinecraft;
import polaris.api.events.impl.InputEvent;
import polaris.api.module.impl.movement.InventoryMove;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.script.Script;
import polaris.utils.inventory.script.ScriptAction;

public final class InventoryFlowManager
implements IMinecraft {
    public static final Script script = new Script();
    public static final Script postScript = new Script();
    private static final Queue<Runnable> TASK_QUEUE = new ConcurrentLinkedQueue<Runnable>();
    private static final int CLOSE_SPRINT_DELAY_TICKS = 0;
    private static final int CLOSE_PACKET_DELAY_TICKS = 0;
    private static final int CLOSE_RESTORE_TICKS = 0;
    private static boolean canMove = true;

    private InventoryFlowManager() {
    }

    public static void tick() {
        Runnable nextTask;
        script.update();
        postScript.update();
        InventoryTask.updateSwapAndUseScript();
        if (script.isFinished() && postScript.isFinished() && !TASK_QUEUE.isEmpty() && (nextTask = TASK_QUEUE.poll()) != null) {
            InventoryFlowManager.addTask(nextTask);
        }
    }

    public static void update() {
        InventoryFlowManager.tick();
    }

    public static void postMotion() {
        postScript.update();
    }

    public static void input(InputEvent event) {
        if (event == null) {
            return;
        }
        InventoryMove inventoryMove = InventoryMove.getInstance();
        if (inventoryMove != null && inventoryMove.isEnabled() && inventoryMove.shouldSuppressSprintInput()) {
            event.setSprinting(false);
        }
        if (canMove) {
            return;
        }
        event.setDirectionalLow(false, false, false, false);
        event.setJumping(false);
        event.setSprinting(false);
    }

    public static void addTask(Runnable task) {
        if (task == null) {
            return;
        }
        if (!script.isFinished() || !postScript.isFinished()) {
            TASK_QUEUE.offer(task);
            return;
        }
        switch (InventoryFlowManager.getSelectedMode()) {
            case "FunTime": {
                script.cleanup().addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.disableMoveKeys();
                    }
                }).addStep(1, new ScriptRunnableAction(task)).addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.enableMoveKeys();
                    }
                });
                break;
            }
            case "SpookyTime": {
                script.cleanup().addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.disableMoveKeys();
                    }
                }).addStep(0, new ScriptRunnableAction(task)).addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.enableMoveKeys();
                    }
                });
                break;
            }
            case "HolyWorld": {
                script.cleanup().addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.disableMoveKeys();
                    }
                }).addStep(0, new ScriptRunnableAction(task)).addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.enableMoveKeys();
                    }
                });
                break;
            }
            case "CopyTime": {
                script.cleanup().addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.disableMoveKeys();
                    }
                }).addStep(0, new ScriptRunnableAction(task)).addStep(0, new ScriptActionAdapter(){

                    @Override
                    public void perform() {
                        InventoryFlowManager.enableMoveKeys();
                    }
                });
                break;
            }
            case "ReallyWorld": 
            case "Normal": {
                task.run();
                break;
            }
            default: {
                task.run();
            }
        }
    }

    public static void disableMoveKeys() {
        canMove = false;
        postScript.cleanup();
        InventoryFlowManager.unPressMoveKeys();
    }

    public static void enableMoveKeys() {
        Script restoreScript = postScript.cleanup().addTickStep(0, new ScriptActionAdapter(){

            @Override
            public void perform() {
                InventoryFlowManager.unPressMoveKeys();
            }
        });
        if (TASK_QUEUE.isEmpty()) {
            restoreScript.addTickStep(0, new ScriptActionAdapter(){

                @Override
                public void perform() {
                    InventoryFlowManager.stopPlayerSprintBeforeClose();
                }
            }).addTickStep(0, new ScriptActionAdapter(){

                @Override
                public void perform() {
                    InventoryTask.closeScreen(true);
                }
            }).addTickStep(0, new ScriptActionAdapter(){

                @Override
                public void perform() {
                    InventoryFlowManager.finishEnableMoveKeys();
                }
            });
            return;
        }
        restoreScript.addTickStep(0, new ScriptActionAdapter(){

            @Override
            public void perform() {
                InventoryFlowManager.finishEnableMoveKeys();
            }
        });
    }

    public static void unPressMoveKeys() {
        if (InventoryFlowManager.mc.options == null) {
            return;
        }
        for (KeyBinding key : InventoryFlowManager.getMoveKeys()) {
            key.setPressed(false);
        }
        InventoryFlowManager.stopSprint();
    }

    public static void updateMoveKeys() {
        if (InventoryFlowManager.mc.options == null || mc.getWindow() == null) {
            return;
        }
        for (KeyBinding key : InventoryFlowManager.getMoveKeys()) {
            key.setPressed(InventoryFlowManager.isCurrentlyPressed(key));
        }
    }

    public static boolean shouldSkipExecution() {
        if (InventoryFlowManager.mc.currentScreen == null) {
            return false;
        }
        if (InventoryFlowManager.mc.currentScreen instanceof ChatScreen || InventoryFlowManager.mc.currentScreen instanceof SignEditScreen || InventoryFlowManager.mc.currentScreen instanceof AnvilScreen || InventoryFlowManager.mc.currentScreen instanceof AbstractCommandBlockScreen || InventoryFlowManager.mc.currentScreen instanceof StructureBlockScreen) {
            return false;
        }
        return !"HolyWorld".equals(InventoryFlowManager.getSelectedMode()) || !(InventoryFlowManager.mc.currentScreen instanceof GenericContainerScreen);
    }

    public static void reset() {
        script.cleanup();
        postScript.cleanup();
        TASK_QUEUE.clear();
        canMove = true;
        InventoryFlowManager.updateMoveKeys();
        InventoryFlowManager.updateSprintKey();
    }

    public static boolean isMovementAllowed() {
        return canMove;
    }

    public static boolean isIdle() {
        return script.isFinished() && postScript.isFinished() && TASK_QUEUE.isEmpty();
    }

    private static void finishEnableMoveKeys() {
        canMove = true;
        InventoryFlowManager.updateMoveKeys();
        InventoryFlowManager.updateSprintKey();
    }

    private static void updateSprintKey() {
        if (InventoryFlowManager.mc.options == null || mc.getWindow() == null) {
            return;
        }
        InventoryFlowManager.mc.options.sprintKey.setPressed(InventoryFlowManager.isCurrentlyPressed(InventoryFlowManager.mc.options.sprintKey));
    }

    private static void stopSprint() {
        if (InventoryFlowManager.mc.options != null) {
            InventoryFlowManager.mc.options.sprintKey.setPressed(false);
        }
    }

    private static void stopPlayerSprintBeforeClose() {
        InventoryFlowManager.stopSprint();
        if (InventoryFlowManager.mc.player != null) {
            InventoryFlowManager.mc.player.setSprinting(false);
        }
    }

    private static String getSelectedMode() {
        InventoryMove inventoryMove = InventoryMove.getInstance();
        if (inventoryMove == null || !inventoryMove.isEnabled()) {
            return "Normal";
        }
        return InventoryFlowManager.normalizeModeName(inventoryMove.getSelectedMode());
    }

    private static String normalizeModeName(String mode) {
        if (mode == null) {
            return "Normal";
        }
        return switch (mode) {
            case "\u0424\u0430\u043d\u0422\u0430\u0439\u043c", "\u0424\u0430\u043d\u0442\u0430\u0439\u043c" -> "FunTime";
            case "\u0421\u043f\u0443\u043a\u0438\u0422\u0430\u0439\u043c" -> "SpookyTime";
            case "\u0425\u043e\u043b\u0438\u0412\u043e\u0440\u043b\u0434" -> "HolyWorld";
            case "\u0420\u0438\u043b\u043b\u0438\u0412\u043e\u0440\u043b\u0434" -> "ReallyWorld";
            case "\u041a\u043e\u043f\u0438\u0422\u0430\u0439\u043c" -> "CopyTime";
            default -> mode;
        };
    }

    private static List<KeyBinding> getMoveKeys() {
        return List.of(InventoryFlowManager.mc.options.forwardKey, InventoryFlowManager.mc.options.backKey, InventoryFlowManager.mc.options.leftKey, InventoryFlowManager.mc.options.rightKey, InventoryFlowManager.mc.options.jumpKey, InventoryFlowManager.mc.options.sprintKey);
    }

    private static boolean isCurrentlyPressed(KeyBinding key) {
        if (mc.getWindow() == null) {
            return false;
        }
        InputUtil.Key inputKey = InputUtil.fromTranslationKey((String)key.getBoundKeyTranslationKey());
        Window window = mc.getWindow();
        long handle = window.getHandle();
        return switch (inputKey.getCategory()) {
            case InputUtil.Type.KEYSYM -> InputUtil.isKeyPressed((Window)window, (int)inputKey.getCode());
            case InputUtil.Type.MOUSE -> {
                if (GLFW.glfwGetMouseButton((long)handle, (int)inputKey.getCode()) == 1) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    private static final class ScriptRunnableAction
    extends ScriptActionAdapter {
        private final Runnable runnable;

        private ScriptRunnableAction(Runnable runnable) {
            this.runnable = runnable;
        }

        @Override
        public void perform() {
            if (this.runnable != null) {
                this.runnable.run();
            }
        }
    }

    private static abstract class ScriptActionAdapter
    implements ScriptAction {
        private ScriptActionAdapter() {
        }
    }
}

