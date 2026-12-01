package a;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile w1 f428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f429d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f431b;

    public s1(Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        t.e.d(applicationContext, "getApplicationContext(...)");
        this.f430a = applicationContext;
        this.f431b = new WeakReference(activity);
    }

    public final String a() {
        Object dVar;
        try {
            dVar = Settings.Secure.getString(this.f430a.getContentResolver(), "android_id");
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        return (String) dVar;
    }

    public final File b() {
        return new x6(this.f430a).b();
    }

    public final void c() {
        try {
            File fileB = b();
            File filesDir = this.f430a.getFilesDir();
            t.e.d(filesDir, "getFilesDir(...)");
            n1.H(fileB, filesDir, a());
        } catch (Throwable unused) {
        }
    }
}
