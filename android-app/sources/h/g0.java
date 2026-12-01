package h;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.TypedValue;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i.f f1054a = new i.f(new a.i1(9));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Typeface f1055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Typeface f1056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Typeface f1057d;

    public static int a(String str, float f2) {
        t.e.e(str, "hex");
        int color = Color.parseColor(str);
        return Color.argb((int) (b.b.h(f2, 0.0f, 1.0f) * 255.0f), Color.red(color), Color.green(color), Color.blue(color));
    }

    public static Typeface b() {
        Typeface typeface = f1055b;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 28) {
            Object objA = f1054a.a();
            t.e.d(objA, "getValue(...)");
            return (Typeface) objA;
        }
        Typeface typeface2 = Typeface.SANS_SERIF;
        Typeface typefaceCreate = Typeface.create(Typeface.SANS_SERIF, 600, false);
        t.e.b(typefaceCreate);
        return typefaceCreate;
    }

    public static int c(Context context, int i2) {
        t.e.e(context, "context");
        return (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static float d(Context context, int i2) {
        t.e.e(context, "context");
        return TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static long e(Context context, long j2) {
        boolean zBooleanValue;
        t.e.e(context, "context");
        if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.0f) {
            return 0L;
        }
        Boolean bool = b.b.f639a;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = context.getApplicationContext().getSharedPreferences("crewcore.v3.prefs", 0).getBoolean("ui.reduce_motion", false);
            b.b.f639a = Boolean.valueOf(zBooleanValue);
        }
        if (zBooleanValue) {
            return 0L;
        }
        return j2;
    }

    public static Typeface f() {
        Typeface typeface = f1057d;
        if (typeface != null) {
            return typeface;
        }
        Object objA = f1054a.a();
        t.e.d(objA, "getValue(...)");
        return (Typeface) objA;
    }

    public static f0 g(Context context) {
        boolean zBooleanValue;
        f0 f0Var = f0.f1036a;
        t.e.e(context, "context");
        Boolean bool = b.b.f639a;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = context.getApplicationContext().getSharedPreferences("crewcore.v3.prefs", 0).getBoolean("ui.reduce_motion", false);
            b.b.f639a = Boolean.valueOf(zBooleanValue);
        }
        if (zBooleanValue) {
            return f0Var;
        }
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        boolean z = powerManager != null && powerManager.isPowerSaveMode();
        if ((Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) > 0.0f) || z) {
            return z ? f0.f1037b : f0.f1038c;
        }
        return f0Var;
    }

    public static Typeface h() {
        Typeface typeface = f1056c;
        if (typeface != null) {
            return typeface;
        }
        Typeface typeface2 = Typeface.SANS_SERIF;
        t.e.d(typeface2, "SANS_SERIF");
        return typeface2;
    }

    public static int i(LauncherActivity launcherActivity) {
        return launcherActivity.getResources().getConfiguration().screenWidthDp >= 600 ? 20 : 16;
    }

    public static float j(Context context, int i2) {
        return TypedValue.applyDimension(2, i2, context.getResources().getDisplayMetrics());
    }
}
