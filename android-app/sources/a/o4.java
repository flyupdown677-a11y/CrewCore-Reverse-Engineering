package a;

import dev.crewcore.modloader.v3.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x4 f342b;

    public /* synthetic */ o4(x4 x4Var, int i2) {
        this.f341a = i2;
        this.f342b = x4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f341a) {
            case 0:
                this.f342b.d("done");
                return;
            case 1:
                this.f342b.d("stalled");
                return;
            case 2:
                x4 x4Var = this.f342b;
                s4 s4Var = x4Var.f573h;
                w4 w4Var = x4Var.f584v;
                if (s4Var == s4.f435b) {
                    w4Var.setVisibility(8);
                    w4Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 3:
                this.f342b.d("stalled");
                return;
            case 4:
                x4 x4Var2 = this.f342b;
                if (x4Var2.f573h == s4.f434a) {
                    x4Var2.f("menu-found");
                    return;
                }
                return;
            case 5:
                this.f342b.k();
                return;
            default:
                x4 x4Var3 = this.f342b;
                int iOrdinal = x4Var3.f573h.ordinal();
                if (iOrdinal == 0) {
                    x4Var3.h(x4Var3.l(R.string.launch_game_not_reported));
                    x4Var3.f("ceiling");
                    return;
                } else if (iOrdinal == 1) {
                    x4Var3.d("ceiling");
                    return;
                } else {
                    if (iOrdinal != 2 && iOrdinal != 3) {
                        throw new i.b();
                    }
                    return;
                }
        }
    }
}
