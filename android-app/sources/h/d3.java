package h;

import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j3 f1020b;

    public /* synthetic */ d3(j3 j3Var, int i2) {
        this.f1019a = i2;
        this.f1020b = j3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1019a) {
            case 0:
                this.f1020b.f1131j.animate().rotation(0.0f).setDuration(70L).start();
                break;
            case 1:
                j3 j3Var = this.f1020b;
                ViewParent parent = j3Var.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(j3Var);
                }
                s.a aVar = j3Var.f1135o;
                j3Var.f1135o = null;
                if (aVar != null) {
                    aVar.a();
                }
                break;
            case 2:
                this.f1020b.k();
                break;
            case 3:
                j3 j3Var2 = this.f1020b;
                j3Var2.f1131j.animate().rotation(-6.0f).setDuration(60L).withEndAction(new d3(j3Var2, 4)).start();
                break;
            default:
                j3 j3Var3 = this.f1020b;
                j3Var3.f1131j.animate().rotation(6.0f).setDuration(90L).withEndAction(new d3(j3Var3, 0)).start();
                break;
        }
    }
}
