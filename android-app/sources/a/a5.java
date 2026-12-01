package a;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.NativeBootstrap;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a5 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LauncherActivity f32b;

    public /* synthetic */ a5(LauncherActivity launcherActivity, int i2) {
        this.f31a = i2;
        this.f32b = launcherActivity;
    }

    @Override // s.a
    public final Object a() {
        Object dVar;
        dev.crewcore.v3.a aVarGameSignIn;
        int i2 = this.f31a;
        final int i3 = 0;
        final int i4 = 1;
        i.h hVar = i.h.f1461a;
        final LauncherActivity launcherActivity = this.f32b;
        switch (i2) {
            case 0:
                h.y0 y0Var = launcherActivity.f797d;
                if (y0Var != null) {
                    y0Var.b();
                }
                return hVar;
            case 1:
                boolean z = LauncherActivity.f791w;
                launcherActivity.k(true);
                return hVar;
            case 2:
                boolean z2 = LauncherActivity.f791w;
                launcherActivity.e();
                return hVar;
            case 3:
                boolean z3 = LauncherActivity.f791w;
                launcherActivity.k(true);
                return hVar;
            case 4:
                boolean z4 = LauncherActivity.f791w;
                try {
                    launcherActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://crewcore.online/")).addFlags(268435456));
                    dVar = Boolean.TRUE;
                    break;
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                Object obj = Boolean.FALSE;
                if (dVar instanceof i.d) {
                    dVar = obj;
                }
                if (!((Boolean) dVar).booleanValue()) {
                    String string = launcherActivity.getString(R.string.browser_unavailable_for, LauncherActivity.f792x);
                    t.e.d(string, "getString(...)");
                    launcherActivity.n(string);
                }
                return hVar;
            case 5:
                h.y2 y2Var = launcherActivity.f803j;
                if (y2Var != null && !y2Var.c()) {
                    h.c0 c0Var = y2Var.f1420c;
                    h.a0 a0Var = c0Var.f991e;
                    h.a0 a0Var2 = h.a0.HOME;
                    if (a0Var != a0Var2) {
                        c0Var.b(a0Var2, false);
                    }
                    y2Var.f1427j = true;
                    y2Var.f1424g.edit().putBoolean("replay", true).apply();
                    y2Var.j(h.u2.f1335a);
                }
                return hVar;
            case 6:
                a2 a2Var = launcherActivity.f804k;
                if (a2Var == null) {
                    return null;
                }
                SharedPreferences sharedPreferences = (SharedPreferences) a2Var.f16e;
                long j2 = sharedPreferences.getLong("legal.terms_accepted_at", 0L);
                Long lValueOf = Long.valueOf(j2);
                if (sharedPreferences.getInt("legal.terms_version", 0) < 1 || j2 <= 0) {
                    return null;
                }
                return lValueOf;
            case 7:
                h.y0 y0Var2 = launcherActivity.f797d;
                if (y0Var2 != null) {
                    y0Var2.b();
                    return hVar;
                }
                t.e.g("home");
                throw null;
            case 8:
                launcherActivity.j(launcherActivity.f806n);
                h.c0 c0Var2 = launcherActivity.f796c;
                if (c0Var2 != null) {
                    c0Var2.f994h.post(new Runnable() { // from class: a.c5
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            LauncherActivity launcherActivity2 = launcherActivity;
                            switch (i5) {
                                case 0:
                                    boolean z5 = LauncherActivity.f791w;
                                    File fileB = new x6(launcherActivity2).b();
                                    NativeBootstrap nativeBootstrap = NativeBootstrap.INSTANCE;
                                    File file = new File(fileB, "runtime");
                                    File file2 = new File(fileB, "managed");
                                    File file3 = new File(new File(fileB, "BepInEx"), "plugins");
                                    File file4 = new File(fileB, "logs");
                                    g6 g6Var = launcherActivity2.f806n.f1310b;
                                    launcherActivity2.runOnUiThread(new q1(launcherActivity2, nativeBootstrap.boot(fileB, file, file2, file3, file4, "com.innersloth.spacemafia", g6Var != null ? g6Var.f176j : null, 4, true), 6));
                                    return;
                                default:
                                    h.y2 y2Var2 = launcherActivity2.f803j;
                                    if (y2Var2 != null) {
                                        y2Var2.e(launcherActivity2.f802i, false);
                                        return;
                                    } else {
                                        t.e.g("tutorial");
                                        throw null;
                                    }
                            }
                        }
                    });
                    return hVar;
                }
                t.e.g("shell");
                throw null;
            case 9:
                h.c0 c0Var3 = launcherActivity.f796c;
                if (c0Var3 == null) {
                    t.e.g("shell");
                    throw null;
                }
                c0Var3.b(h.a0.HELP, true);
                h.t0 t0Var = launcherActivity.f798e;
                if (t0Var != null) {
                    t0Var.j(t0Var.f1306n);
                    return hVar;
                }
                t.e.g("help");
                throw null;
            case 10:
                h.c0 c0Var4 = launcherActivity.f796c;
                if (c0Var4 != null) {
                    c0Var4.b(h.a0.ACCOUNT, true);
                    return hVar;
                }
                t.e.g("shell");
                throw null;
            case 11:
                boolean z5 = LauncherActivity.f791w;
                launcherActivity.e();
                return hVar;
            case 12:
                boolean z6 = LauncherActivity.f791w;
                launcherActivity.g();
                return hVar;
            case 13:
                h.c cVar = launcherActivity.f799f;
                if (cVar == null) {
                    t.e.g("account");
                    throw null;
                }
                if (!cVar.j()) {
                    String string2 = launcherActivity.getString(R.string.account_offline);
                    t.e.d(string2, "getString(...)");
                    launcherActivity.n(string2);
                }
                return hVar;
            case 14:
                h.c cVar2 = launcherActivity.f799f;
                if (cVar2 == null) {
                    t.e.g("account");
                    throw null;
                }
                if (cVar2.q) {
                    return Long.valueOf((SystemClock.elapsedRealtime() - cVar2.f985t) / 1000);
                }
                return null;
            case 15:
                boolean z7 = LauncherActivity.f791w;
                LauncherActivity.UiSectionSink uiSectionSinkC = launcherActivity.c();
                return (uiSectionSinkC == null || (aVarGameSignIn = uiSectionSinkC.gameSignIn()) == null) ? dev.crewcore.v3.a.f814a : aVarGameSignIn;
            case 16:
                boolean z8 = LauncherActivity.f791w;
                LauncherActivity.UiSectionSink uiSectionSinkC2 = launcherActivity.c();
                if (uiSectionSinkC2 != null) {
                    return uiSectionSinkC2.gameSignInExpiresAt();
                }
                return null;
            case 17:
                boolean z9 = LauncherActivity.f791w;
                return new s1(launcherActivity);
            case 18:
                boolean z10 = LauncherActivity.f791w;
                launcherActivity.f();
                return hVar;
            case 19:
                boolean z11 = LauncherActivity.f791w;
                launcherActivity.h();
                return hVar;
            case 20:
                boolean z12 = LauncherActivity.f791w;
                String string3 = launcherActivity.getString(R.string.home_guest_off_restored);
                t.e.d(string3, "getString(...)");
                launcherActivity.n(string3);
                return hVar;
            case 21:
                boolean z13 = LauncherActivity.f791w;
                String string4 = launcherActivity.getString(R.string.home_mods_off_restored);
                t.e.d(string4, "getString(...)");
                launcherActivity.n(string4);
                return hVar;
            case 22:
                boolean z14 = LauncherActivity.f791w;
                launcherActivity.m();
                return hVar;
            case 23:
                h.t1 t1Var = launcherActivity.f806n;
                if (!t1Var.f1318j) {
                    launcherActivity.j(h.t1.a(t1Var, false, null, null, null, false, null, false, false, false, h.k1.f1161c, null, false, null, null, null, null, 129535));
                    new Thread(new Runnable() { // from class: a.c5
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i3;
                            LauncherActivity launcherActivity2 = launcherActivity;
                            switch (i5) {
                                case 0:
                                    boolean z15 = LauncherActivity.f791w;
                                    File fileB = new x6(launcherActivity2).b();
                                    NativeBootstrap nativeBootstrap = NativeBootstrap.INSTANCE;
                                    File file = new File(fileB, "runtime");
                                    File file2 = new File(fileB, "managed");
                                    File file3 = new File(new File(fileB, "BepInEx"), "plugins");
                                    File file4 = new File(fileB, "logs");
                                    g6 g6Var = launcherActivity2.f806n.f1310b;
                                    launcherActivity2.runOnUiThread(new q1(launcherActivity2, nativeBootstrap.boot(fileB, file, file2, file3, file4, "com.innersloth.spacemafia", g6Var != null ? g6Var.f176j : null, 4, true), 6));
                                    return;
                                default:
                                    h.y2 y2Var2 = launcherActivity2.f803j;
                                    if (y2Var2 != null) {
                                        y2Var2.e(launcherActivity2.f802i, false);
                                        return;
                                    } else {
                                        t.e.g("tutorial");
                                        throw null;
                                    }
                            }
                        }
                    }, "crewcore-debug-boot").start();
                }
                return hVar;
            default:
                boolean z15 = LauncherActivity.f791w;
                launcherActivity.e();
                return hVar;
        }
    }
}
