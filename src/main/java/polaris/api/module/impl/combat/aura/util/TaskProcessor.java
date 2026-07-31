package polaris.api.module.impl.combat.aura.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class TaskProcessor<T> {
    private final List<Task<T>> activeTasks = new ArrayList<Task<T>>();
    private int tickCounter;

    public void addTask(Task<T> task) {
        if (task != null) {
            this.activeTasks.add(task);
            this.activeTasks.sort(Comparator.comparingInt(Task::priority).reversed());
        }
    }

    public T fetchActiveTaskValue() {
        return this.activeTasks.isEmpty() ? null : (T)this.activeTasks.getFirst().value();
    }

    public int tickCounter() {
        return this.tickCounter;
    }

    public void tick(int ticks) {
        this.tickCounter += ticks;
        Iterator<Task<T>> iterator = this.activeTasks.iterator();
        while (iterator.hasNext()) {
            Task<T> task = iterator.next();
            task.age += ticks;
            if (task.age < task.duration()) continue;
            iterator.remove();
        }
    }

    public void clear() {
        this.activeTasks.clear();
        this.tickCounter = 0;
    }

    public static final class Task<T> {
        private final int duration;
        private final int priority;
        private final Object provider;
        private final T value;
        private int age;

        public Task(int duration, int priority, Object provider, T value) {
            this.duration = Math.max(1, duration);
            this.priority = priority;
            this.provider = provider;
            this.value = value;
        }

        public int duration() {
            return this.duration;
        }

        public int priority() {
            return this.priority;
        }

        public Object provider() {
            return this.provider;
        }

        public T value() {
            return this.value;
        }
    }
}

