package a;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f305a = new n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f306b = ThreadLocal.withInitial(new m0());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedDeque f307c = new ConcurrentLinkedDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicInteger f308d = new AtomicInteger(0);

    public final void a(Context context, String str) {
        t.e.e(context, "context");
        t.e.e(str, "line");
        b(new x6(context).b(), str);
    }

    public final synchronized void b(File file, String str) {
        t.e.e(file, "workspace");
        t.e.e(str, "line");
        try {
            ConcurrentLinkedDeque concurrentLinkedDeque = f307c;
            concurrentLinkedDeque.addLast(((SimpleDateFormat) f306b.get()).format(new Date()) + " " + str);
            AtomicInteger atomicInteger = f308d;
            if (atomicInteger.incrementAndGet() > 60) {
                concurrentLinkedDeque.pollFirst();
                atomicInteger.decrementAndGet();
            }
        } catch (Throwable unused) {
        }
        try {
            Log.i("CrewCore", str);
        } catch (Throwable unused2) {
        }
        try {
            if (!file.isDirectory()) {
                return;
            }
            File file2 = new File(file, "logs");
            if (!file2.isDirectory() && !file2.mkdirs()) {
                return;
            }
            File file3 = new File(file2, "launcher.log");
            String str2 = ((SimpleDateFormat) f306b.get()).format(new Date()) + " " + str + "\n";
            Charset charset = y.a.f1571a;
            t.e.e(str2, "text");
            t.e.e(charset, "charset");
            FileOutputStream fileOutputStream = new FileOutputStream(file3, true);
            try {
                p.j.L(fileOutputStream, str2, charset);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b.f(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
