package a;

import android.app.LocaleManager;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.LocaleList;
import android.os.Process;
import android.view.View;
import android.widget.LinearLayout;
import dev.crewcore.v3.GameHostActivity;
import dev.crewcore.v3.LauncherActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f551c;

    public /* synthetic */ x2(Object obj, Object obj2, int i2) {
        this.f549a = i2;
        this.f550b = obj;
        this.f551c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f549a;
        Object obj = this.f551c;
        Object obj2 = this.f550b;
        switch (i2) {
            case 0:
                int i3 = GameHostActivity.D;
                n0.f305a.b((File) obj2, "already-armed:user-chose-restart");
                ((GameHostActivity) obj).finishAffinity();
                Process.killProcess(Process.myPid());
                break;
            case 1:
                h.a2 a2Var = (h.a2) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                if (!a2Var.f943j && linearLayout.isEnabled()) {
                    a2Var.f937d.a();
                    break;
                }
                break;
            default:
                h4 h4Var = (h4) obj2;
                LauncherActivity launcherActivity = ((h.w1) obj).f1372b;
                h4.f194b.getClass();
                if (h4Var != c0.e(launcherActivity)) {
                    String str = h4Var.f199a;
                    if (Build.VERSION.SDK_INT < 33) {
                        SharedPreferences.Editor editorEdit = launcherActivity.getSharedPreferences("crewcore.v3.prefs", 0).edit();
                        if (str == null) {
                            editorEdit.remove("ui.language");
                        } else {
                            editorEdit.putString("ui.language", str);
                        }
                        editorEdit.apply();
                        launcherActivity.recreate();
                        break;
                    } else {
                        LocaleManager localeManagerA = h2.a(launcherActivity.getSystemService(h2.k()));
                        if (localeManagerA != null) {
                            localeManagerA.setApplicationLocales(str == null ? LocaleList.getEmptyLocaleList() : LocaleList.forLanguageTags(str));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
