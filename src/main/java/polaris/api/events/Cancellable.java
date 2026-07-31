package polaris.api.events;

public interface Cancellable {
    public boolean isCancelled();

    public void setCancelled(boolean var1);

    default public void cancel() {
        this.setCancelled(true);
    }
}

