package a;

import android.os.Looper;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class i3 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f214b;

    public i3(File file, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f213a = file;
        this.f214b = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Object dVar;
        t.e.e(thread, "thread");
        t.e.e(th, "thrown");
        try {
            j3 j3Var = j3.f236a;
            dVar = Boolean.valueOf(j3.d(th, thread == Looper.getMainLooper().getThread(), thread.getName()));
        } catch (Throwable th2) {
            dVar = new i.d(th2);
        }
        Object obj = Boolean.FALSE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        if (!((Boolean) dVar).booleanValue()) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f214b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
                return;
            }
            return;
        }
        try {
            synchronized (j3.f236a) {
                int i2 = j3.f240e;
                j3.f240e = i2 + 1;
                if (i2 < 5) {
                    n0.f305a.b(this.f213a, j3.b(thread, th));
                }
            }
        } catch (Throwable unused) {
        }
    }
}
