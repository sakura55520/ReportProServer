package dataunity.core.cluster.gossip;

import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.management.Notification;
import javax.management.NotificationListener;

public class GossiperManager extends Gossiper implements NotificationListener {

    private static final GossiperManager INSTANCE = new GossiperManager();
    private final AtomicBoolean shutdown = new AtomicBoolean(false);
    private List<Gossiper> remoteGossipers;


    private GossiperManager() {
        super(INSTANCE);
    }

    public static GossiperManager getInstance() {
        return INSTANCE;
    }

    public void startGossiper() {

        runReceiveThread();

    }

    @Override
    public void startTimer() {
        addNotificationListener(new SyncGossiperStatus(), null, this);
        addNotification("sync", "sync heartbeat", null,
            new Date(System.currentTimeMillis() + timeout));
    }

    public void resetTimer() {
        removeAllNotifications();
        addNotification("sync", "sync heartbeat", null,
            new Date(System.currentTimeMillis() + timeout));
    }

    private void runReceiveThread() {
        new Thread(() -> {

        }).start();
    }

    @Override
    public void handleNotification(Notification notification, Object handback) {

    }

    public List<Gossiper> getRemoteGossipers() {
        return remoteGossipers;
    }

    public void setRemoteGossipers(List<Gossiper> remoteGossipers) {
        this.remoteGossipers = remoteGossipers;
    }

    public AtomicBoolean getShutdown() {
        return shutdown;
    }
}
