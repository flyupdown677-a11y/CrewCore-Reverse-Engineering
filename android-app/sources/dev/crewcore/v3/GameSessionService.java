package dev.crewcore.v3;

import a.n0;
import a.x6;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import dev.crewcore.modloader.v3.R;
import i.d;
import i.h;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public final class GameSessionService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f789a = 0;

    public final void a() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("crewcore-game-session", getString(R.string.game_session_channel), 2);
            notificationChannel.setShowBadge(false);
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable unused) {
            }
        }
        Notification notificationBuild = new Notification.Builder(this, "crewcore-game-session").setContentTitle(getString(R.string.game_session_title)).setContentText(getString(R.string.game_session_text)).setSmallIcon(android.R.drawable.stat_sys_download_done).setOngoing(true).build();
        e.d(notificationBuild, "build(...)");
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(4202, notificationBuild, 1073741824);
        } else {
            startForeground(4202, notificationBuild);
        }
    }

    public final void b(String str) {
        try {
            n0.f305a.b(new x6(this).b(), str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        Object dVar;
        try {
            a();
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        if (!(dVar instanceof d)) {
            b("session:guard=foreground");
        }
        Throwable thA = i.e.a(dVar);
        if (thA == null) {
            return 2;
        }
        b("session:guard=failed:".concat(thA.getClass().getSimpleName()));
        try {
            stopSelf();
            return 2;
        } catch (Throwable unused) {
            return 2;
        }
    }

    public final void onTimeout(int i2, int i3) {
        b("session:guard=timeout");
        try {
            stopSelf();
        } catch (Throwable unused) {
        }
    }
}
