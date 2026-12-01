package dev.crewcore.v3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import dev.crewcore.modloader.v3.R;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public final class DiscordLinkService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f766a = 0;

    public final void a() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("crewcore-discord-link", getString(R.string.discord_wait_channel), 2);
            notificationChannel.setShowBadge(false);
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable unused) {
            }
        }
        Notification notificationBuild = new Notification.Builder(this, "crewcore-discord-link").setContentTitle(getString(R.string.discord_wait_title)).setContentText(getString(R.string.discord_wait_text)).setSmallIcon(android.R.drawable.stat_sys_download_done).setOngoing(true).build();
        e.d(notificationBuild, "build(...)");
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(4201, notificationBuild, 1);
        } else {
            startForeground(4201, notificationBuild);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        try {
            a();
            return 2;
        } catch (Throwable unused) {
            return 2;
        }
    }

    public final void onTimeout(int i2, int i3) {
        try {
            stopSelf();
        } catch (Throwable unused) {
        }
    }
}
