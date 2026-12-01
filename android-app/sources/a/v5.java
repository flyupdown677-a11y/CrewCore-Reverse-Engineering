package a;

import android.app.Activity;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u5 f510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u5 f511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u5 f512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u5 f513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f514e;

    static {
        u5 u5Var = new u5(R.string.mods_crewcore_name, R.string.mods_crewcore_body, R.drawable.mod_crewcore, "CrewCore.online", "ModMenuCrew.dll", true);
        f510a = u5Var;
        u5 u5Var2 = new u5(R.string.mods_vivid_name, R.string.mods_vivid_body, R.drawable.mod_vividcolors, "dev.crewcore.v3.vividcolors", "CrewCore.V3.VividColors.dll", false);
        f511b = u5Var2;
        u5 u5Var3 = new u5(R.string.mods_uga_name, R.string.mods_uga_body, R.drawable.mod_ugauga, "dev.crewcore.v3.ugauga", "CrewCore.V3.UgaUga.dll", false);
        f512c = u5Var3;
        u5 u5Var4 = new u5(R.string.mods_pet_name, R.string.mods_pet_body, R.drawable.mod_mimicorepet, "dev.crewcore.v3.mimicorepet", "CrewCore.V3.MimiCorePet.dll", false);
        f513d = u5Var4;
        f514e = j.l.F(u5Var, u5Var2, u5Var3, u5Var4);
    }

    public static boolean a(Activity activity, u5 u5Var) {
        Object dVar;
        t.e.e(u5Var, "mod");
        boolean z = u5Var.f490e;
        try {
            dVar = Boolean.valueOf(activity.getSharedPreferences("crewcore.mods", 0).getBoolean(u5Var.f486a, z));
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object objValueOf = Boolean.valueOf(z);
        if (dVar instanceof i.d) {
            dVar = objValueOf;
        }
        return ((Boolean) dVar).booleanValue();
    }

    public static void b(LauncherActivity launcherActivity, u5 u5Var, boolean z) {
        t.e.e(u5Var, "mod");
        try {
            launcherActivity.getSharedPreferences("crewcore.mods", 0).edit().putBoolean(u5Var.f486a, z).apply();
        } catch (Throwable unused) {
        }
    }
}
