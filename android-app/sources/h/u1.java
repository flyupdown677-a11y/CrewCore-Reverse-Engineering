package h;

import android.os.SystemClock;
import android.view.View;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f1333a = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f1334b = Collections.newSetFromMap(new WeakHashMap());

    public static boolean a() {
        return SystemClock.uptimeMillis() - f1333a < 15000;
    }

    public static void b() {
        boolean zA = a();
        f1333a = SystemClock.uptimeMillis();
        if (zA) {
            return;
        }
        Set set = f1334b;
        t.e.d(set, "views");
        Iterator it = j.k.a0(set).iterator();
        while (it.hasNext()) {
            ((View) it.next()).invalidate();
        }
    }
}
