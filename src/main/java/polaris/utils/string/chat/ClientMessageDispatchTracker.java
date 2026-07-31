package polaris.utils.string.chat;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configurator;

public final class ClientMessageDispatchTracker {
    private static final ThreadLocal<Integer> DEPTH = ThreadLocal.withInitial(() -> 0);
    private static final Object LOCK = new Object();
    private static int globalDepth;
    private static Level previousRootLevel;

    private ClientMessageDispatchTracker() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void begin() {
        Object object = LOCK;
        synchronized (object) {
            if (globalDepth++ == 0) {
                try {
                    LoggerContext context = LoggerContext.getContext((boolean)false);
                    if (context != null && context.getConfiguration() != null && context.getConfiguration().getRootLogger() != null) {
                        previousRootLevel = context.getConfiguration().getRootLogger().getLevel();
                    }
                    Configurator.setRootLevel((Level)Level.OFF);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        DEPTH.set(DEPTH.get() + 1);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void end() {
        int depth = DEPTH.get() - 1;
        if (depth <= 0) {
            DEPTH.remove();
        } else {
            DEPTH.set(depth);
        }
        Object object = LOCK;
        synchronized (object) {
            if (globalDepth > 0 && --globalDepth == 0) {
                try {
                    Configurator.setRootLevel((Level)(previousRootLevel != null ? previousRootLevel : Level.INFO));
                }
                catch (Throwable throwable) {
                }
                finally {
                    previousRootLevel = null;
                }
            }
        }
    }
}

