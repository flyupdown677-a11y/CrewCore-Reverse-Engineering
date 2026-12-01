package h;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q0 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f1261b;

    public /* synthetic */ q0(t0 t0Var, int i2) {
        this.f1260a = i2;
        this.f1261b = t0Var;
    }

    @Override // s.a
    public final Object a() {
        switch (this.f1260a) {
            case 0:
                this.f1261b.f1298e.a();
                break;
            case 1:
                this.f1261b.f1299f.a();
                break;
            case 2:
                this.f1261b.f1300g.a();
                break;
            case 3:
                t0 t0Var = this.f1261b;
                t0Var.j(t0Var.f1306n);
                break;
            case 4:
                this.f1261b.f1301h.a();
                break;
            case 5:
                t0 t0Var2 = this.f1261b;
                t0Var2.j(t0Var2.f1307o);
                break;
            default:
                t0 t0Var3 = this.f1261b;
                FrameLayout frameLayout = t0Var3.f1306n;
                FrameLayout frameLayout2 = t0Var3.f1307o;
                if (frameLayout2.getVisibility() == 0) {
                    t0Var3.e(frameLayout2);
                } else if (frameLayout.getVisibility() == 0) {
                    t0Var3.e(frameLayout);
                }
                return i.h.f1461a;
        }
        return i.h.f1461a;
    }
}
