package a;

import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z4 implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LauncherActivity f633b;

    public /* synthetic */ z4(LauncherActivity launcherActivity, int i2) {
        this.f632a = i2;
        this.f633b = launcherActivity;
    }

    @Override // s.l
    public final Object c(Object obj) {
        String string;
        int i2 = this.f632a;
        i.h hVar = i.h.f1461a;
        LauncherActivity launcherActivity = this.f633b;
        switch (i2) {
            case 0:
                w1 w1Var = (w1) obj;
                boolean z = LauncherActivity.f791w;
                t.e.e(w1Var, "outcome");
                launcherActivity.j(launcherActivity.f806n);
                if (w1Var instanceof u1) {
                    string = launcherActivity.getString(R.string.account_discord_signed_in_as, ((u1) w1Var).f473a);
                } else {
                    if (!(w1Var instanceof v1)) {
                        throw new i.b();
                    }
                    string = launcherActivity.getString(R.string.account_discord_not_completed);
                }
                t.e.b(string);
                launcherActivity.n(string);
                return hVar;
            case 1:
                String str = (String) obj;
                boolean z2 = LauncherActivity.f791w;
                t.e.e(str, "message");
                launcherActivity.n(str);
                return hVar;
            case 2:
                String str2 = (String) obj;
                boolean z3 = LauncherActivity.f791w;
                t.e.e(str2, "it");
                launcherActivity.n(str2);
                return hVar;
            case 3:
                String str3 = (String) obj;
                boolean z4 = LauncherActivity.f791w;
                t.e.e(str3, "it");
                launcherActivity.n(str3);
                return hVar;
            default:
                e4 e4Var = (e4) obj;
                boolean z5 = LauncherActivity.f791w;
                t.e.e(e4Var, "s");
                launcherActivity.runOnUiThread(new q1(launcherActivity, e4Var, 4));
                return hVar;
        }
    }
}
