package a;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g3 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f150b;

    public /* synthetic */ g3(int i2, Object obj) {
        this.f149a = i2;
        this.f150b = obj;
    }

    @Override // s.a
    public final Object a() {
        Object dVar;
        Object dVar2;
        switch (this.f149a) {
            case 0:
                h3 h3Var = (h3) this.f150b;
                h3Var.f189a.runOnUiThread(new l1(2, h3Var));
                return i.h.f1461a;
            case 1:
                return LauncherUiSectionImpl.attach$lambda$17((LauncherUiSectionImpl) this.f150b);
            case 2:
                LauncherActivity launcherActivity = ((h.w1) this.f150b).f1372b;
                String packageName = launcherActivity.getPackageName();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)).setPackage("com.android.vending");
                t.e.d(intent, "setPackage(...)");
                try {
                    launcherActivity.startActivity(intent);
                    dVar = Boolean.TRUE;
                    break;
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                if (i.e.a(dVar) != null) {
                    try {
                        launcherActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
                        dVar2 = Boolean.TRUE;
                    } catch (Throwable th2) {
                        dVar2 = new i.d(th2);
                    }
                    Object obj = Boolean.FALSE;
                    if (dVar2 instanceof i.d) {
                        dVar2 = obj;
                    }
                    dVar = (Boolean) dVar2;
                    break;
                }
                return i.h.f1461a;
            default:
                a2 a2Var = (a2) this.f150b;
                LauncherActivity launcherActivity2 = (LauncherActivity) a2Var.f12a;
                FrameLayout frameLayout = (FrameLayout) a2Var.f17f;
                if (frameLayout != null) {
                    ((SharedPreferences) a2Var.f16e).edit().putInt("legal.terms_version", 1).putLong("legal.terms_accepted_at", System.currentTimeMillis()).apply();
                    n0.f305a.a(launcherActivity2, "legal:accepted:v1");
                    ArrayList arrayList = (ArrayList) a2Var.f18g;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        i.c cVar = (i.c) obj2;
                        ((View) cVar.f1454a).setImportantForAccessibility(((Number) cVar.f1455b).intValue());
                    }
                    arrayList.clear();
                    a2Var.f17f = null;
                    frameLayout.setEnabled(false);
                    frameLayout.animate().alpha(0.0f).setDuration(h.g0.e(launcherActivity2, 220L)).withEndAction(new q1(a2Var, frameLayout, 10)).start();
                    ((a5) a2Var.f15d).a();
                }
                return i.h.f1461a;
        }
    }
}
