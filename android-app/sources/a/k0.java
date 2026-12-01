package a;

import android.os.Process;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f253c;

    public k0(File file, String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f251a = file;
        this.f252b = str;
        this.f253c = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Throwable th2;
        File file = this.f251a;
        t.e.e(thread, "thread");
        t.e.e(th, "thrown");
        try {
            if (file.isDirectory()) {
                l0 l0Var = l0.f277a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = this.f252b;
                String name = thread.getName();
                t.e.d(name, "getName(...)");
                th2 = th;
                try {
                    String strA = l0.a(jCurrentTimeMillis, str, name, th2, j.k.a0(n0.f307c));
                    File file2 = new File(file, "crash.log");
                    p.j.J(file2, l0.c(file2.isFile() ? p.j.H(file2, y.a.f1571a) : "", strA), y.a.f1571a);
                } catch (Throwable unused) {
                }
            } else {
                th2 = th;
            }
        } catch (Throwable unused2) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f253c;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(10);
        }
    }
}
