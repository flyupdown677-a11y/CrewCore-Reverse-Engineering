package h;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f1005a = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f1006b = Collections.newSetFromMap(new WeakHashMap());

    public static boolean a() {
        return SystemClock.uptimeMillis() - f1005a < 120000;
    }

    public static f0 b(Context context) {
        f0 f0VarG = g0.g(context);
        f0 f0Var = f0.f1036a;
        return f0VarG == f0Var ? f0Var : f0.f1038c;
    }

    public static void c() {
        boolean zA = a();
        f1005a = SystemClock.uptimeMillis();
        if (zA) {
            return;
        }
        Set set = f1006b;
        t.e.d(set, "views");
        Iterator it = j.k.a0(set).iterator();
        while (it.hasNext()) {
            ((View) it.next()).invalidate();
        }
    }
}
