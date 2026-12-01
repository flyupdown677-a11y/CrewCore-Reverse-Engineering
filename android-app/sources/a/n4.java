package a;

import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import dev.crewcore.v3.GameHostActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GameHostActivity f316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t2 f326k;
    public z l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t2 f327m;

    public n4(GameHostActivity gameHostActivity, File file, j jVar) {
        this.f316a = gameHostActivity;
        this.f317b = file;
        this.f318c = jVar;
        this.f319d = new File(file, "bridge");
    }

    public static boolean a(View view) {
        if (view instanceof SurfaceView) {
            SurfaceView surfaceView = (SurfaceView) view;
            SurfaceHolder holder = surfaceView.getHolder();
            if (holder != null) {
                Surface surface = holder.getSurface();
                if (surface == null || !surface.isValid() || surfaceView.getWidth() <= 0 || surfaceView.getHeight() <= 0) {
                }
                return true;
            }
            return false;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                t.e.d(childAt, "getChildAt(...)");
                if (a(childAt)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        Object dVar;
        if (this.f322g) {
            try {
                Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: a.m4
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j2) {
                        Object dVar2;
                        boolean zBooleanValue;
                        View decorView;
                        n4 n4Var = this.f299a;
                        if (n4Var.f322g) {
                            n4Var.f321f++;
                            try {
                                Window window = n4Var.f316a.getWindow();
                                if (window == null || (decorView = window.getDecorView()) == null) {
                                    zBooleanValue = false;
                                } else {
                                    dVar2 = Boolean.valueOf(n4.a(decorView));
                                    Object obj = Boolean.FALSE;
                                    if (dVar2 instanceof i.d) {
                                        dVar2 = obj;
                                    }
                                    zBooleanValue = ((Boolean) dVar2).booleanValue();
                                }
                            } catch (Throwable th) {
                                dVar2 = new i.d(th);
                            }
                            if (!zBooleanValue) {
                                int i2 = n4Var.f321f;
                                if (i2 < 1200) {
                                    n4Var.b();
                                    return;
                                }
                                n4Var.f322g = false;
                                n0.f305a.b(n4Var.f317b, "launch:game-surface-gave-up:frames=" + i2);
                                return;
                            }
                            n4Var.f322g = false;
                            if (n4Var.f323h) {
                                return;
                            }
                            n4Var.f323h = true;
                            n0.f305a.b(n4Var.f317b, "launch:game-surface-live:frames=" + n4Var.f321f);
                            t2 t2Var = n4Var.f326k;
                            if (t2Var != null) {
                                t2Var.a();
                            }
                        }
                    }
                });
                dVar = i.h.f1461a;
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            if (i.e.a(dVar) != null) {
                this.f322g = false;
            }
        }
    }
}
