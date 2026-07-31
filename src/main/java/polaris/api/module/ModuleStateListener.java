package polaris.api.module;

import polaris.api.module.Module;

@FunctionalInterface
public interface ModuleStateListener {
    public void onChanged(Module var1);
}

