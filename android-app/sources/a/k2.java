package a;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import dev.crewcore.v3.GameHostActivity;
import java.io.File;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i2 f256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClassLoader f257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Resources f258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j2 f259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f261g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(GameHostActivity gameHostActivity, i2 i2Var, ClassLoader classLoader, Resources resources) {
        super(gameHostActivity);
        t.e.e(gameHostActivity, "base");
        this.f255a = gameHostActivity;
        this.f256b = i2Var;
        this.f257c = classLoader;
        this.f258d = resources;
        this.f260f = l3.b();
        this.f261g = new AtomicBoolean(false);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        j2 j2Var = this.f259e;
        if (j2Var != null) {
            return j2Var;
        }
        Context applicationContext = super.getApplicationContext();
        t.e.d(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo = new ApplicationInfo(this.f256b.f212d);
        applicationInfo.nativeLibraryDir = new File(this.f255a.getFilesDir(), "game-libs").getAbsolutePath();
        return applicationInfo;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        AssetManager assets = this.f258d.getAssets();
        t.e.d(assets, "getAssets(...)");
        return assets;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return this.f257c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageCodePath() {
        String absolutePath = this.f256b.f209a.getAbsolutePath();
        t.e.d(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[EDGE_INSN: B:19:0x0057->B:21:0x005c BREAK  A[LOOP:0: B:9:0x0027->B:20:0x0059]] */
    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        StackTraceElement stackTraceElement;
        String str = this.f256b.f212d.packageName;
        if (!this.f260f || !Looper.getMainLooper().isCurrentThread()) {
            t.e.b(str);
            return str;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Set set = l3.f283a;
            t.e.b(stackTrace);
            int length = stackTrace.length;
            int i2 = 0;
            while (true) {
                stackTraceElement = null;
                if (i2 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement2 = stackTrace[i2];
                if (!t.e.a(stackTraceElement2.getMethodName(), "getPackageName")) {
                    String className = stackTraceElement2.getClassName();
                    if (!l3.f283a.contains(className)) {
                        if (!t.e.a(className, "android.view.ViewRootImpl")) {
                            t.e.b(className);
                            if (!y.r.i(className, "android.view.ViewRootImpl$", false)) {
                                break;
                            }
                            stackTraceElement = stackTraceElement2;
                            break;
                        }
                        stackTraceElement = stackTraceElement2;
                        break;
                    }
                }
                i2++;
            }
            if (stackTraceElement == null) {
                t.e.b(str);
                return str;
            }
            int i3 = 1;
            if (this.f261g.compareAndSet(false, true)) {
                new Handler(Looper.getMainLooper()).post(new q1(this, "window-package:loader:at=" + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName(), i3));
            }
            String packageName = this.f255a.getPackageName();
            t.e.d(packageName, "getPackageName(...)");
            return packageName;
        } catch (Throwable unused) {
            t.e.b(str);
            return str;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageResourcePath() {
        String absolutePath = this.f256b.f209a.getAbsolutePath();
        t.e.d(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.f258d;
    }
}
