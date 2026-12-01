package g;

import a.n0;
import a.o5;
import a.q5;
import a.x6;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.accounts.googlemerge.gen.AuthBridgeAbi;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LauncherUiSectionImpl f907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.g f908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f910d;

    public p(LauncherUiSectionImpl launcherUiSectionImpl, d.g gVar, Activity activity, Handler handler) {
        this.f907a = launcherUiSectionImpl;
        this.f908b = gVar;
        this.f909c = activity;
        this.f910d = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LauncherUiSectionImpl launcherUiSectionImpl = this.f907a;
        d.g gVar = launcherUiSectionImpl.operation;
        if (gVar != this.f908b) {
            return;
        }
        b.g gVar2 = gVar.f711c;
        int iOrdinal = AuthBridgeAbi.INSTANCE.state().ordinal();
        c.a aVar = c.a.f675k;
        c.a aVar2 = c.a.f676m;
        c.a aVar3 = c.a.f678o;
        c.a aVar4 = c.a.f679p;
        c.a aVar5 = c.a.f674j;
        c.a aVar6 = c.a.f673i;
        switch (iOrdinal) {
            case 3:
                if (gVar2.f652b == aVar6) {
                    gVar2.b(aVar5);
                }
                break;
            case 4:
                if (gVar2.f652b == aVar6) {
                    gVar2.b(aVar5);
                }
                String str = gVar.f713e;
                if (str != null) {
                    b.a aVar7 = gVar2.f654d;
                    if (aVar7 != null) {
                        Set set = b.g.f650f;
                        if (!b.b.k(aVar7.f637a, str)) {
                            t.e.e(gVar2.f652b, "at");
                        } else if (gVar2.f()) {
                            gVar2.a();
                            t.e.e(gVar2.f652b, "at");
                        } else if (gVar2.c(aVar) != null) {
                            gVar2.f655e.a();
                            gVar2.f654d = null;
                        } else {
                            t.e.e(gVar2.f652b, "at");
                        }
                    } else {
                        t.e.e(gVar2.f652b, "at");
                    }
                }
                break;
            case 5:
                if (gVar2.f652b == aVar6) {
                    gVar2.b(aVar5);
                }
                String str2 = gVar.f713e;
                if (str2 != null) {
                    gVar2.d(str2);
                }
                break;
            case 6:
                gVar2.getClass();
                gVar2.e(aVar2);
                gVar.b();
                break;
            case 7:
                gVar2.getClass();
                gVar2.e(aVar3);
                gVar.b();
                break;
            case 8:
                gVar2.getClass();
                gVar2.e(aVar4);
                gVar.b();
                break;
        }
        c.a aVar8 = gVar.f711c.f652b;
        launcherUiSectionImpl.renderAccount(gVar);
        int iOrdinal2 = aVar8.ordinal();
        Activity activity = this.f909c;
        switch (iOrdinal2) {
            case 10:
                q5 q5Var = launcherUiSectionImpl.memory;
                if (q5Var != null) {
                    q5Var.d(o5.f344b);
                }
                launcherUiSectionImpl.refreshRecall();
                try {
                    y.g gVar3 = a.c.f59a;
                    if (a.c.b(new x6(activity).b()) != a.b.f38b) {
                        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_connected), "#3FD07A");
                    } else {
                        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_connected_guest), "#F7C531");
                    }
                    break;
                } catch (Exception unused) {
                }
                break;
            case 11:
                try {
                    new a.e((Context) activity).f("googlemerge");
                    break;
                } catch (Exception unused2) {
                }
                q5 q5Var2 = launcherUiSectionImpl.memory;
                if (q5Var2 != null) {
                    q5Var2.d(o5.f345c);
                }
                launcherUiSectionImpl.refreshRecall();
                launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_rejected), "#FF6B73");
                break;
            case 12:
                q5 q5Var3 = launcherUiSectionImpl.memory;
                if (q5Var3 != null) {
                    q5Var3.d(o5.f346d);
                }
                launcherUiSectionImpl.refreshRecall();
                launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_expired), "#F7C531");
                break;
            case 13:
            default:
                launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_ready_open_game), "#F7C531");
                break;
            case 14:
                launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_cancelled), "#9C95D4");
                break;
        }
        if (aVar8 == aVar || aVar8 == c.a.l) {
            n0.f305a.a(activity, "auth:terminal:" + aVar8.name());
            return;
        }
        if (aVar8 != aVar2 && aVar8 != aVar3 && aVar8 != aVar4) {
            this.f910d.postDelayed(this, 1000L);
            return;
        }
        n0.f305a.a(activity, "auth:terminal:" + aVar8.name());
    }
}
