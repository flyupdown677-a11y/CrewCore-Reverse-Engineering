package h;

import a.q6;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.os.PersistableBundle;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b2 f953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f954c;

    public /* synthetic */ b(b2 b2Var, Object obj, int i2) {
        this.f952a = i2;
        this.f953b = b2Var;
        this.f954c = obj;
    }

    @Override // s.a
    public final Object a() {
        switch (this.f952a) {
            case 0:
                c cVar = (c) this.f953b;
                String str = ((q6) this.f954c).f383a;
                LauncherActivity launcherActivity = cVar.f969a;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) launcherActivity.getSystemService(ClipboardManager.class);
                    if (clipboardManager != null) {
                        ClipData clipDataNewPlainText = ClipData.newPlainText("CrewCore key", str);
                        ClipDescription description = clipDataNewPlainText.getDescription();
                        PersistableBundle persistableBundle = new PersistableBundle();
                        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
                        description.setExtras(persistableBundle);
                        clipboardManager.setPrimaryClip(clipDataNewPlainText);
                        Toast.makeText(launcherActivity, cVar.f(R.string.account_keys_copied), 0).show();
                        break;
                    }
                } catch (Throwable unused) {
                }
                break;
            default:
                w wVar = (w) this.f953b;
                v vVar = (v) this.f954c;
                LauncherActivity launcherActivity2 = wVar.f1359a;
                FrameLayout frameLayout = wVar.f1367i;
                wVar.f1364f.setText(vVar.f1345a);
                wVar.f1365g.setText(vVar.f1346b);
                TextView textView = wVar.f1366h;
                String strF = wVar.f(vVar.f1347c);
                if (strF == null) {
                    strF = wVar.g(R.string.credits_licence_missing);
                }
                textView.setText(strF);
                frameLayout.setVisibility(0);
                long jE = g0.e(launcherActivity2, 230L);
                if (jE != 0) {
                    frameLayout.setAlpha(0.0f);
                    frameLayout.setTranslationX(g0.d(launcherActivity2, 16));
                    frameLayout.animate().alpha(1.0f).translationX(0.0f).setDuration(jE).setInterpolator(e0.f1021a).start();
                }
                break;
        }
        return i.h.f1461a;
    }
}
