package a;

import android.widget.LinearLayout;
import android.widget.TextView;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f97a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f98b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f99c;

    public /* synthetic */ e1(Object obj, Object obj2, int i2) {
        this.f97a = i2;
        this.f98b = obj;
        this.f99c = obj2;
    }

    @Override // s.l
    public final Object c(Object obj) {
        int i2 = this.f97a;
        i.h hVar = i.h.f1461a;
        Object obj2 = this.f99c;
        Object obj3 = this.f98b;
        switch (i2) {
            case 0:
                g1 g1Var = (g1) obj3;
                String str = (String) obj;
                t.e.e(str, "raw");
                StringBuilder sb = new StringBuilder();
                sb.append('{');
                n1.C(sb, "token", str);
                sb.append(',');
                n1.C(sb, "username", g1Var.f142b);
                sb.append(',');
                n1.C(sb, "discord_id", g1Var.f141a);
                sb.append(',');
                n1.C(sb, "avatar", g1Var.f143c);
                sb.append(',');
                n1.C(sb, "hwid", ((d1) obj2).f82a);
                sb.append('}');
                String string = sb.toString();
                t.e.d(string, "toString(...)");
                return string;
            case 1:
                LauncherActivity.UiSectionSink uiSectionSink = (LauncherActivity.UiSectionSink) obj3;
                LauncherActivity launcherActivity = (LauncherActivity) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                boolean z = LauncherActivity.f791w;
                t.e.e(linearLayout, "column");
                if (uiSectionSink != null) {
                    uiSectionSink.attach(launcherActivity, linearLayout);
                }
                return hVar;
            default:
                h.w1 w1Var = (h.w1) obj3;
                u5 u5Var = (u5) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                u5 u5Var2 = v5.f510a;
                v5.b(w1Var.f1372b, u5Var, zBooleanValue);
                ((TextView) w1Var.f1377g).setVisibility(0);
                ((a5) w1Var.f1375e).a();
                p1 p1Var = (p1) w1Var.f1376f;
                if (p1Var != null) {
                    p1Var.b(u5Var, bool);
                }
                return hVar;
        }
    }
}
