package h;

import a.b6;
import a.z5;
import android.content.SharedPreferences;
import android.media.SoundPool;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f2 implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f1042b;

    public /* synthetic */ f2(w1 w1Var, int i2) {
        this.f1041a = i2;
        this.f1042b = w1Var;
    }

    @Override // s.l
    public final Object c(Object obj) {
        String str = "game";
        switch (this.f1041a) {
            case 0:
                w1 w1Var = this.f1042b;
                int iIntValue = ((Integer) obj).intValue();
                LauncherActivity launcherActivity = w1Var.f1372b;
                b6 b6Var = b6.values()[iIntValue];
                t.e.e(b6Var, "value");
                try {
                    SharedPreferences.Editor editorEdit = launcherActivity.getSharedPreferences("crewcore.v3.prefs", 0).edit();
                    int iOrdinal = b6Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            str = "balanced";
                        } else {
                            if (iOrdinal != 2) {
                                throw new i.b();
                            }
                            str = "native";
                        }
                    }
                    editorEdit.putString("quality.render", str).apply();
                } catch (Throwable unused) {
                }
                return i.h.f1461a;
            case 1:
                z5 z5Var = z5.f635b;
                w1 w1Var2 = this.f1042b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                try {
                    w1Var2.f1372b.getSharedPreferences("crewcore.v3.prefs", 0).edit().putString("quality.frameRate", (zBooleanValue ? z5Var : z5.f634a) == z5Var ? "screen" : "game").apply();
                    break;
                } catch (Throwable unused2) {
                }
                return i.h.f1461a;
            case 2:
                try {
                    this.f1042b.f1372b.getSharedPreferences("crewcore.account", 0).edit().putBoolean("guestFallback", ((Boolean) obj).booleanValue()).apply();
                    break;
                } catch (Throwable unused3) {
                }
                return i.h.f1461a;
            case 3:
                w1 w1Var3 = this.f1042b;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                LauncherActivity launcherActivity2 = w1Var3.f1372b;
                b.b.f639a = bool;
                launcherActivity2.getApplicationContext().getSharedPreferences("crewcore.v3.prefs", 0).edit().putBoolean("ui.reduce_motion", zBooleanValue2).apply();
                return i.h.f1461a;
            default:
                w1 w1Var4 = this.f1042b;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                SoundPool soundPool = l0.f1167a;
                try {
                    w1Var4.f1372b.getSharedPreferences("crewcore.v3.prefs", 0).edit().putBoolean("ui.guide_sounds", zBooleanValue3).apply();
                    break;
                } catch (Throwable unused4) {
                }
                return i.h.f1461a;
        }
    }
}
