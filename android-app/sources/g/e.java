package g;

import a.n1;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f886e;

    public /* synthetic */ e(o oVar, LauncherUiSectionImpl launcherUiSectionImpl, Activity activity, String str) {
        this.f882a = 1;
        this.f885d = oVar;
        this.f883b = launcherUiSectionImpl;
        this.f886e = activity;
        this.f884c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f882a) {
            case 0:
                LauncherUiSectionImpl.paintAccountAvatar$lambda$67((Context) this.f885d, this.f884c, (String) this.f886e, (LauncherUiSectionImpl) this.f883b);
                break;
            case 1:
                LauncherUiSectionImpl.runFlow$lambda$52$lambda$51((o) this.f885d, (LauncherUiSectionImpl) this.f883b, (Activity) this.f886e, this.f884c);
                break;
            case 2:
                h.c cVar = (h.c) this.f885d;
                String str = (String) this.f886e;
                h.h hVar = (h.h) this.f883b;
                LauncherActivity launcherActivity = cVar.f969a;
                Bitmap bitmapZ = n1.l(launcherActivity, this.f884c, str) ? n1.z(launcherActivity, str) : null;
                if (bitmapZ != null) {
                    launcherActivity.runOnUiThread(new e(cVar, str, hVar, bitmapZ, 3));
                }
                break;
            default:
                h.c cVar2 = (h.c) this.f885d;
                h.h hVar2 = (h.h) this.f886e;
                Bitmap bitmap = (Bitmap) this.f883b;
                if (t.e.a(cVar2.f978j, this.f884c)) {
                    hVar2.a(bitmap);
                }
                break;
        }
    }

    public /* synthetic */ e(Object obj, String str, Object obj2, Object obj3, int i2) {
        this.f882a = i2;
        this.f885d = obj;
        this.f884c = str;
        this.f886e = obj2;
        this.f883b = obj3;
    }
}
