package dev.crewcore.v3;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import dev.crewcore.v3.RestartActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class RestartActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f813a = 0;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int intExtra = getIntent().getIntExtra("dev.crewcore.v3.restart.MAIN_PID", 0);
        new Thread(new Runnable() { // from class: a.e6
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = RestartActivity.f813a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 5000;
                while (true) {
                    int i3 = intExtra;
                    if (i3 <= 0) {
                        break;
                    }
                    if (!new File("/proc/" + i3).exists() || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                        break;
                    } else {
                        SystemClock.sleep(50L);
                    }
                }
                RestartActivity restartActivity = this;
                restartActivity.runOnUiThread(new l1(4, restartActivity));
            }
        }, "crewcore-restart").start();
    }
}
