package h;

import a.e5;
import android.app.AlertDialog;
import dev.crewcore.modloader.v3.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v0 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f1349b;

    public /* synthetic */ v0(y0 y0Var, int i2) {
        this.f1348a = i2;
        this.f1349b = y0Var;
    }

    @Override // s.a
    public final Object a() {
        switch (this.f1348a) {
            case 0:
                y0 y0Var = this.f1349b;
                y0Var.f1393a.getWindow().getDecorView().performHapticFeedback(1);
                y0Var.f1395c.a();
                break;
            case 1:
                y0 y0Var2 = this.f1349b;
                AlertDialog.Builder negativeButton = new AlertDialog.Builder(y0Var2.f1393a).setTitle(y0Var2.e(R.string.home_vanilla_now_title)).setMessage(y0Var2.e(R.string.home_vanilla_now_body)).setPositiveButton(y0Var2.e(R.string.interop_action_play_vanilla), new g.i(1, y0Var2)).setNegativeButton(y0Var2.e(R.string.action_cancel), new e5(1));
                t.e.d(negativeButton, "setNegativeButton(...)");
                b.b.A(negativeButton);
                break;
            case 2:
                this.f1349b.f1396d.a();
                break;
            case 3:
                this.f1349b.f1399g.a();
                break;
            default:
                y0 y0Var3 = this.f1349b;
                y0Var3.f1401i.a();
                y0Var3.b();
                break;
        }
        return i.h.f1461a;
    }
}
