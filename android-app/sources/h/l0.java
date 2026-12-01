package h;

import android.content.Context;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SoundPool f1167a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f1170d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f1172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static k0 f1173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f1174h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Context f1176j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f1168b = new int[k0.values().length];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean[] f1169c = new boolean[k0.values().length];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean[] f1171e = new boolean[k0.values().length];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static float f1175i = 1.0f;

    public static void a() {
        try {
            SoundPool soundPool = f1167a;
            if (soundPool != null) {
                soundPool.release();
            }
        } catch (Throwable unused) {
        }
        f1167a = null;
        f1173g = null;
        j.i.G(f1171e);
        f1172f = false;
        j.i.G(f1169c);
    }

    public static boolean b(Context context) {
        Object dVar;
        try {
            dVar = Boolean.valueOf(context.getSharedPreferences("crewcore.v3.prefs", 0).getBoolean("ui.guide_sounds", true));
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.TRUE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        return ((Boolean) dVar).booleanValue();
    }

    public static void c(Context context, k0 k0Var, float f2) {
        SoundPool soundPool = f1167a;
        if (soundPool == null) {
            return;
        }
        if (!b(context)) {
            if (f1172f) {
                return;
            }
            f1172f = true;
            a.n0.f305a.a(context, "tutorial:sounds:muted=".concat("off"));
            return;
        }
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null && audioManager.getStreamVolume(3) == 0 && !f1172f) {
            f1172f = true;
            a.n0.f305a.a(context, "tutorial:sounds:muted=".concat("media-volume-0"));
        }
        int iOrdinal = k0Var.ordinal();
        boolean[] zArr = f1171e;
        if (!zArr[iOrdinal]) {
            zArr[k0Var.ordinal()] = true;
            a.n0.f305a.a(context, "tutorial:sound:" + k0Var.name());
        }
        if (f1169c[k0Var.ordinal()]) {
            try {
                int i2 = f1168b[k0Var.ordinal()];
                float f3 = k0Var.f1159b;
                soundPool.play(i2, f3, f3, 1, 0, b.b.h(f2, 0.5f, 2.0f));
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        if (y.r.i(k0Var.name(), "VOICE", false)) {
            return;
        }
        f1173g = k0Var;
        f1174h = SystemClock.uptimeMillis();
        f1175i = b.b.h(f2, 0.5f, 2.0f);
    }
}
