package a;

import dev.crewcore.v3.GameHostActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t2 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x4 f451b;

    public /* synthetic */ t2(x4 x4Var, int i2) {
        this.f450a = i2;
        this.f451b = x4Var;
    }

    @Override // s.a
    public final Object a() {
        int i2 = this.f450a;
        i.h hVar = i.h.f1461a;
        x4 x4Var = this.f451b;
        switch (i2) {
            case 0:
                int i3 = GameHostActivity.D;
                x4Var.c(t4.f462g);
                break;
            default:
                int i4 = GameHostActivity.D;
                File file = x4Var.f567b;
                if (x4Var.r) {
                    x4Var.r = false;
                    n0 n0Var = n0.f305a;
                    n0Var.b(file, "launch-screen:game-live");
                    r4 r4Var = x4Var.f572g;
                    if (r4Var == r4.f416b || r4Var == r4.f417c) {
                        x4Var.f572g = r4.f420f;
                        n0Var.b(file, "launch-screen:account-released-by-game-ready");
                        x4Var.a();
                    }
                    x4Var.c(t4.f466k);
                    x4Var.c(t4.l);
                    x4Var.n();
                }
                break;
        }
        return hVar;
    }
}
