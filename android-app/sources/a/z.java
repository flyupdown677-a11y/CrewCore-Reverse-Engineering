package a;

import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.TextView;
import dev.crewcore.v3.GameHostActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f618b;

    public /* synthetic */ z(int i2, Object obj) {
        this.f617a = i2;
        this.f618b = obj;
    }

    @Override // s.l
    public final Object c(Object obj) {
        int i2 = this.f617a;
        i.h hVar = i.h.f1461a;
        Object obj2 = this.f618b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                t.e.e(str, "line");
                n0.f305a.a((Context) obj2, str);
                return hVar;
            case 1:
                Application application = (Application) obj;
                int i3 = GameHostActivity.D;
                t.e.e(application, "it");
                application.onConfigurationChanged((Configuration) obj2);
                return hVar;
            case 2:
                x4 x4Var = (x4) obj2;
                Integer num = (Integer) obj;
                int i4 = GameHostActivity.D;
                if (num != null && num.intValue() > 0) {
                    x4Var.f571f = num;
                }
                x4Var.c(t4.f465j);
                return hVar;
            case 3:
                d3 d3Var = (d3) obj;
                t.e.e(d3Var, "it");
                return Boolean.valueOf(d3Var.f84a.compareTo((String) obj2) >= 0);
            case 4:
                String str2 = (String) obj;
                t.e.e(str2, "line");
                n0.f305a.b((File) obj2, "interop:".concat(str2));
                return hVar;
            case 5:
                h.c cVar = (h.c) obj2;
                w1 w1Var = (w1) obj;
                t.e.e(w1Var, "outcome");
                cVar.q = false;
                cVar.f974f.removeCallbacks(cVar.f986u);
                cVar.f976h.setEnabled(true);
                cVar.d(w1Var);
                cVar.f973e.a();
                cVar.f972d.c(w1Var);
                return hVar;
            case 6:
                ((ImageView) obj2).setImageTintList(ColorStateList.valueOf(((Integer) obj).intValue()));
                return hVar;
            case 7:
                ((GradientDrawable) obj2).setColor(((Integer) obj).intValue());
                return hVar;
            case 8:
                ((TextView) obj2).setTextColor(((Integer) obj).intValue());
                return hVar;
            default:
                h.y2 y2Var = (h.y2) obj2;
                h.a0 a0Var = (h.a0) obj;
                t.e.e(a0Var, "tab");
                h.u2 u2Var = y2Var.f1426i;
                int i5 = u2Var == null ? -1 : h.v2.f1358a[u2Var.ordinal()];
                int i6 = 11;
                if (i5 != 3) {
                    if (i5 == 8 && a0Var == h.a0.ACCOUNT) {
                        h.j3 j3Var = y2Var.f1425h;
                        if (j3Var != null) {
                            j3Var.b();
                        }
                        h.j3 j3Var2 = y2Var.f1425h;
                        if (j3Var2 != null) {
                            j3Var2.postDelayed(new q1(y2Var, h.u2.f1342h, i6), 320L);
                        }
                    }
                } else if (a0Var == h.a0.MODS) {
                    h.j3 j3Var3 = y2Var.f1425h;
                    if (j3Var3 != null) {
                        j3Var3.b();
                    }
                    h.j3 j3Var4 = y2Var.f1425h;
                    if (j3Var4 != null) {
                        j3Var4.postDelayed(new q1(y2Var, h.u2.f1338d, i6), 320L);
                    }
                }
                return hVar;
        }
    }
}
