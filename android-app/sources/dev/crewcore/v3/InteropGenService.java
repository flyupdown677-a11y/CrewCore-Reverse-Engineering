package dev.crewcore.v3;

import a.l0;
import a.q1;
import a.x6;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicBoolean;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public final class InteropGenService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f790a = new AtomicBoolean(false);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        e.e(intent, "intent");
        try {
            l0.f277a.b(this, new x6(this).b());
        } catch (Throwable unused) {
        }
        String stringExtra = intent.getStringExtra("dev.crewcore.v3.interopgen.LOG_DIR");
        if (stringExtra != null && f790a.compareAndSet(false, true)) {
            new Thread(new q1(this, stringExtra, 3), "crewcore-interopgen").start();
        }
        return new Binder();
    }
}
