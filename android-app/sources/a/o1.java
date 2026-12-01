package a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.DiscordLinkService;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f339d;

    public /* synthetic */ o1(Object obj, Object obj2, Object obj3, int i2) {
        this.f336a = i2;
        this.f337b = obj;
        this.f338c = obj2;
        this.f339d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Object dVar;
        String str;
        Object dVar2;
        int i2 = 8;
        int i3 = 0;
        switch (this.f336a) {
            case 0:
                s1 s1Var = (s1) this.f337b;
                m1 m1Var = (m1) this.f338c;
                z zVar = (z) this.f339d;
                try {
                    File fileB = s1Var.b();
                    c0 c0Var = new c0();
                    p1 p1Var = new p1(0, s1Var);
                    i1 i1Var = new i1(1);
                    File filesDir = s1Var.f430a.getFilesDir();
                    t.e.d(filesDir, "getFilesDir(...)");
                    dVar = new a2(fileB, c0Var, p1Var, i1Var, filesDir, new r1(0, s1Var)).b(s1Var.a());
                    break;
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                Throwable thA = i.e.a(dVar);
                if (thA != null) {
                    Log.w("CrewCore.DiscordLink", "discord link failed: ".concat(thA.getClass().getSimpleName()));
                    dVar = new v1(x1.f535d);
                }
                w1 w1Var = (w1) dVar;
                try {
                    n0 n0Var = n0.f305a;
                    File fileB2 = s1Var.b();
                    if (w1Var instanceof u1) {
                        str = "discord-link:ok";
                    } else {
                        if (!(w1Var instanceof v1)) {
                            throw new i.b();
                        }
                        str = "discord-link:refused:" + ((v1) w1Var).f494a;
                    }
                    n0Var.b(fileB2, str);
                } catch (Throwable unused) {
                }
                Activity activity = (Activity) s1Var.f431b.get();
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    activity.runOnUiThread(new q1(zVar, w1Var, i3));
                } else if ((w1Var instanceof u1) || !(s1.f428c instanceof u1)) {
                    s1.f428c = w1Var;
                }
                m1Var.f291b = false;
                Thread thread = m1Var.f292c;
                if (thread != null) {
                    thread.interrupt();
                }
                m1Var.f292c = null;
                int i4 = DiscordLinkService.f766a;
                Context context = s1Var.f430a;
                t.e.e(context, "context");
                try {
                    context.stopService(new Intent(context, (Class<?>) DiscordLinkService.class));
                    break;
                } catch (Throwable unused2) {
                }
                s1.f429d.set(false);
                return;
            case 1:
                File file = (File) this.f337b;
                ClassLoader classLoader = (ClassLoader) this.f338c;
                j2 j2Var = (j2) this.f339d;
                Thread.sleep(60000L);
                n0 n0Var2 = n0.f305a;
                n0Var2.b(file, "ad-sdk:forced-init:starting");
                Class<?> cls = Class.forName("com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig", true, classLoader);
                Object objNewInstance = Class.forName("com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig$Builder", true, classLoader).getConstructor(String.class).newInstance("ca-app-pub-3940256099942544~3347511713");
                Class.forName("com.google.android.libraries.ads.mobile.sdk.MobileAds", true, classLoader).getMethod("initialize", Context.class, cls).invoke(null, j2Var, objNewInstance.getClass().getMethod("build", null).invoke(objNewInstance, null));
                n0Var2.b(file, "ad-sdk:forced-init:returned");
                return;
            case 2:
                ((p1) this.f337b).b((String) this.f338c, (Integer) this.f339d);
                return;
            case 3:
                LauncherActivity launcherActivity = (LauncherActivity) this.f337b;
                g6 g6Var = (g6) this.f338c;
                w6 w6Var = (w6) this.f339d;
                boolean z = LauncherActivity.f791w;
                launcherActivity.getClass();
                try {
                    LauncherActivity.UiSectionSink uiSectionSinkC = launcherActivity.c();
                    if (uiSectionSinkC != null) {
                        uiSectionSinkC.runVaultSelfTest(launcherActivity, new File(new x6(launcherActivity).b(), "logs"));
                    }
                    break;
                } catch (Throwable unused3) {
                }
                try {
                    dVar2 = new t0(launcherActivity).a(g6Var, w6Var);
                    break;
                } catch (Throwable th2) {
                    dVar2 = new i.d(th2);
                }
                Throwable thA2 = i.e.a(dVar2);
                if (thA2 != null) {
                    dVar2 = new s0(false, null, 0, launcherActivity.getString(R.string.logs_error_unexpected, thA2.getClass().getSimpleName()), 6);
                }
                launcherActivity.f812v = false;
                launcherActivity.runOnUiThread(new q1(launcherActivity, (s0) dVar2, 5));
                return;
            case 4:
                LauncherUiSectionImpl.paintAccountAvatar$lambda$67$lambda$66((LauncherUiSectionImpl) this.f337b, (String) this.f338c, (Bitmap) this.f339d);
                return;
            case 5:
                LauncherUiSectionImpl.runFlow$lambda$52((LauncherUiSectionImpl) this.f337b, (Activity) this.f338c, (String) this.f339d);
                return;
            case 6:
                TextView textView = (TextView) this.f337b;
                h.t tVar = (h.t) this.f338c;
                FrameLayout frameLayout = (FrameLayout) this.f339d;
                if (textView.getParent() == null) {
                    return;
                }
                i.f fVar = h.g0.f1054a;
                long jE = h.g0.e(tVar.f1293a, 150L);
                if (jE == 0) {
                    frameLayout.removeView(textView);
                    return;
                } else {
                    textView.animate().alpha(0.0f).translationY(h.g0.d(tVar.f1293a, 8)).setDuration(jE).setInterpolator(h.e0.f1022b).withEndAction(new q1(frameLayout, textView, i2)).start();
                    return;
                }
            case 7:
                h.c0 c0Var2 = (h.c0) this.f337b;
                h.a0 a0Var = (h.a0) this.f338c;
                h.b2 b2Var = (h.b2) this.f339d;
                if (c0Var2.f991e != a0Var) {
                    b2Var.c().setVisibility(8);
                    b2Var.c().setAlpha(1.0f);
                    b2Var.c().setTranslationX(0.0f);
                    return;
                }
                return;
            case 8:
                h.o0 o0Var = (h.o0) this.f337b;
                Context context2 = (Context) this.f338c;
                ConcurrentHashMap concurrentHashMap = ((h.p0) this.f339d).B;
                ArrayList arrayListG = j.l.G(Integer.valueOf(o0Var.f1222a), o0Var.f1223b, Integer.valueOf(o0Var.f1224c));
                int size = arrayListG.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayListG.get(i5);
                    i5++;
                    int iIntValue = ((Number) obj).intValue();
                    h.e eVar = h.f.f1035a;
                    t.e.b(context2);
                    Bitmap bitmapA = h.f.a(context2, iIntValue, false);
                    if (bitmapA != null) {
                        int iA = h.e2.a(iIntValue);
                        if (!concurrentHashMap.containsKey(Integer.valueOf(iA))) {
                            concurrentHashMap.put(Integer.valueOf(iA), Float.valueOf(h.p0.b(bitmapA)));
                        }
                    }
                }
                return;
            default:
                h.y2 y2Var = (h.y2) this.f337b;
                h.j3 j3Var = (h.j3) this.f338c;
                h.u2 u2Var = (h.u2) this.f339d;
                if (y2Var.f1425h == j3Var) {
                    y2Var.d(u2Var);
                    return;
                }
                return;
        }
    }
}
