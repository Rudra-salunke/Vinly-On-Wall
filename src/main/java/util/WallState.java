package util;

import java.util.concurrent.atomic.AtomicReference;

public class WallState {

    private static final long ONLINE_WINDOW_MS = 5_000;

    private static final WallState INSTANCE = new WallState();

    private volatile long lastPollMillis = 0;
    private final AtomicReference<String> pendingToken = new AtomicReference<>();

    private WallState() {
    }

    public static WallState getInstance() {
        return INSTANCE;
    }
    public void markPolled() {
        lastPollMillis = System.currentTimeMillis();
    }
    public boolean isOnline() {
        return System.currentTimeMillis() - lastPollMillis < ONLINE_WINDOW_MS;
    }
    public void setPending(String token) {
        pendingToken.set(token);
    }
    public String takePending() {
        return pendingToken.getAndSet(null);
    }
}
